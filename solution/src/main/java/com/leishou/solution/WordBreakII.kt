package com.leishou.solution

/*
    Given a string s and a dictionary of strings wordDict, add spaces in s to construct a sentence
    where each word is a valid dictionary word. Return all such possible sentences in any order.
    Note that the same word in the dictionary may be reused multiple times in the segmentation.

    1 <= s.length <= 20
    1 <= wordDict.length <= 1000
    1 <= wordDict[i].length <= 10
    s and wordDict[i] consist of only lowercase English letters.
    All the strings of wordDict are unique.
    Input is generated in a way that the length of the answer doesn't exceed 10^5.
 */
class WordBreakII {
    fun wordBreak(s: String, wordDict: List<String>): List<String> {
        val dict = WordDictionary()
        for (w in wordDict) {
            dict.insertWord(w)
        }

        return dict.dfsSearch(s)
    }

    class TrieNode {
        val children = Array<TrieNode?>(26) { null }
        var isEnd = false
    }

    class WordDictionary {
        private val root = TrieNode()
        fun insertWord(word: String) {
            var node = root
            for (i in word.indices) {
                val c = word[i]
                if (node.children[c - 'a'] == null) {
                    node.children[c - 'a'] = TrieNode()
                }

                node = node.children[c - 'a']!!
            }

            node.isEnd = true
        }

        fun dfsSearch(string: String): List<String> {
            val length = string.length
            val result = mutableListOf<String>()
            // remember from i to string end, can be split or not
            val memo = BooleanArray(length + 1) { false }
            memo[length] = true
            for (start in length - 1 downTo 0) {
                var node = root
                for (end in start until length) {
                    node = node.children[string[end] - 'a']?: break
                    if (node.isEnd && memo[end + 1]) {
                        memo[start] = true
                        break
                    }
                }
            }

            if (!memo[0]) {
                return emptyList()
            }

            val path = StringBuilder(length * 2)
            // start: inclusive.
            fun dfs(start: Int) {
                if (start == length) {
                    result.add(path.toString())
                    return
                }

                var node = root
                for (i in start until length) {
                    node = node.children[string[i] - 'a'] ?: break
                    if (!node.isEnd || !memo[i + 1])
                        continue

                    val oldLen = path.length
                    if (oldLen > 0) {
                        path.append(" ")
                    }
                    path.append(string.substring(start, i + 1))
                    dfs(i + 1)
                    path.setLength(oldLen)
                }

            }

            dfs(0)
            return result
        }
    }
}