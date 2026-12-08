package com.leishou.solution

/*
    There is an authentication system that works with authentication tokens. For each session,
    the user will receive a new authentication token that will expire timeToLive seconds after
    the currentTime. If the token is renewed, the expiry time will be extended to expire timeToLive
    seconds after the (potentially different) currentTime.

    Implement the AuthenticationManager class:

    1, AuthenticationManager(int timeToLive) constructs the AuthenticationManager and sets the
       timeToLive.
    2, generate(string tokenId, int currentTime) generates a new token with the given tokenId at the
       given currentTime in seconds.
    3, renew(string tokenId, int currentTime) renews the unexpired token with the given tokenId at
       the given currentTime in seconds. If there are no unexpired tokens with the given tokenId,
       the request is ignored, and nothing happens.
    4, countUnexpiredTokens(int currentTime) returns the number of unexpired tokens at the given
    currentTime.

    Note that if a token expires at time t, and another action happens on time t (renew or
    countUnexpiredTokens), the expiration takes place before the other actions.

    1 <= timeToLive <= 10^8
    1 <= currentTime <= 10^8
    1 <= tokenId.length <= 5
    tokenId consists only of lowercase letters.
    All calls to generate will contain unique values of tokenId.
    The values of currentTime across all the function calls will be strictly increasing.
    At most 2000 calls will be made to all functions combined.
 */
class AuthenticationManager(private val timeToLive: Int) {
    private val tokenToExpired = HashMap<String, Int>()
    private val tree = SparseIndexedTree(1, 200_000_000)

    fun generate(tokenId: String, currentTime: Int) {
        val exp = currentTime + timeToLive
        tokenToExpired[tokenId] = exp
        tree.insert(exp)
    }

    fun renew(tokenId: String, currentTime: Int) {
        val expired = tokenToExpired[tokenId]?: return
        if (expired > currentTime) {
            val previous = tokenToExpired[tokenId]!!
            val exp = currentTime + timeToLive
            tokenToExpired[tokenId] = currentTime + timeToLive
            tree.remove(previous)
            tree.insert(exp)
        }
    }

    fun countUnexpiredTokens(currentTime: Int): Int {
        return tree.queryMore(currentTime).toInt()
    }

    class SparseIndexedTree(val min: Int, val max: Int) {
        private val offset = 1 - min
        private val size = max - min + 1
        private val tree = HashMap<Int, Int>()
        private val freqTree = HashMap<Int, Int>()
        private var totalCount = 0L

        fun insert(num: Int) {
            totalCount++
            var index = offset + num
            freqTree[index] = (freqTree[index]?: 0) + 1
            while (index <= size) {
                tree[index] = (tree[index]?: 0) + 1
                index += index and -index
            }
        }

        fun remove(num: Int) {
            var index = offset + num
            val freq = freqTree[index] ?: return
            if (freq <= 0) {
                return
            }

            totalCount--
            freqTree[index] = freq - 1
            while (index <= size) {
                val newCount = tree[index]!! - 1
                if (newCount == 0) {
                    tree.remove(index)
                } else {
                    tree[index] = newCount
                }
                index += index and -index
            }
        }

        private fun queryLessOrEqual(target: Int): Long {
            if (target < min) return 0L
            if (target >= max) return totalCount
            var result = 0L
            var index = offset + target
            while (index > 0) {
                result += tree[index]?: 0
                index -= index and -index
            }

            return result
        }

        fun queryMore(target: Int): Long {
            return totalCount - queryLessOrEqual(target)
        }
    }
}