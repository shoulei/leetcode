package com.leishou.solution

/*
    Given two sorted arrays nums1 and nums2 of size m and n respectively, return the median of the
    two sorted arrays.
    The overall run time complexity should be O(log (m+n)).

    nums1.length == m
    nums2.length == n
    0 <= m <= 1000
    0 <= n <= 1000
    1 <= m + n <= 2000
    -10^6 <= nums1[i], nums2[i] <= 10^6
 */
class MedianTwoArrays {
    fun findMedianSortedArrays(nums1: IntArray, nums2: IntArray): Double {
        val isFirstSmall = nums1.size <= nums2.size
        val small = if (isFirstSmall) nums1 else nums2
        val big = if (isFirstSmall) nums2 else nums1
        val m = small.size
        val n = big.size
        val isOdd = (m + n) % 2 == 1

        var left = 0
        var right = m
        val leftHalf = (m + n + 1) ushr 1

        while (left <= right) {
            val i = (left + right) ushr 1
            val j = leftHalf - i
            val smallLeft = if (i > 0) small[i - 1] else Int.MIN_VALUE
            val bigLeft = if (j > 0) big[j - 1] else Int.MIN_VALUE
            val smallRight = if (i < m) small[i] else Int.MAX_VALUE
            val bigRight = if (j < n) big[j] else Int.MAX_VALUE
            val leftMax = maxOf(smallLeft, bigLeft)
            val rightMin = minOf(smallRight, bigRight)
            if (leftMax <= rightMin) {
                return if (isOdd) leftMax.toDouble() else (leftMax + rightMin) * 0.5
            } else {
                if (i > 0 && smallLeft > bigRight) {
                    right = i - 1
                } else if (bigLeft > smallRight) {
                    left = i + 1
                }
            }
        }

        throw NoSuchElementException()
    }

    fun findMedianSortedArrays_(nums1: IntArray, nums2: IntArray): Double {
        val n = nums1.size
        val m = nums2.size
        var i = 0
        var j = 0
        val mid0: Int = (n + m) / 2
        val mid1: Int = if ((m + n) % 2 == 0)  mid0 - 1 else mid0
        val top = mid0 + 1
        var v0 = 0
        var v1 = 0
        for (index in 0 until top) {
            val v: Int = when {
                i < n -> {
                    if (j < m) {
                        if (nums1[i] < nums2[j]) {
                            nums1[i++]
                        } else {
                            nums2[j++]
                        }
                    } else {
                        nums1[i++]
                    }
                }
                else -> {
                    if (j < m) {
                        nums2[j++]
                    } else {
                        throw Exception("Invalid branch")
                    }
                }
            }

            if (index == mid0) v0 = v
            if (index == mid1) v1 = v
        }

        return (v0 + v1) / 2.0
    }
}