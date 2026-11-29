package com.leishou.solution

class Candy {
    fun candy(ratings: IntArray): Int {
        val n = ratings.size
        if (n < 2)
            return n

        // start from index 1
        var candy = 1
        var up = 0
        var down = 0
        var peek = 0
        for (i in 1 until n) {
            when {
                ratings[i] > ratings[i - 1] -> {
                    up++
                    down = 0
                    peek = up
                    candy += up + 1
                }

                ratings[i] < ratings[i - 1] -> {
                    up = 0
                    down++
                    candy += down
                    if (down > peek) {
                        candy++
                    }
                }

                else -> {
                    up = 0
                    down = 0
                    peek = 0
                    candy++
                }
            }
        }

        return candy
    }
}