package com.leishou.solution

/*
    Suppose an array of length n sorted in ascending order is rotated between 1 and n times.
    For example, the array nums = [0, 1, 4, 4, 5, 6, 7] might become:

    [4, 5, 6, 7, 0, 1, 4] if it was rotated 4 times.
    [0, 1, 4, 4, 5, 6, 7] if it was rotated 7 times.
    Notice that rotating an array [a[0], a[1], a[2], ..., a[n-1]] 1 time results in the array
    [a[n-1], a[0], a[1], a[2], ..., a[n-2]].

    Given the sorted rotated array nums that may contain duplicates, return the minimum element of this array.
    You must decrease the overall operation steps as much as possible.

    n == nums.length
    1 <= n <= 5000
    -5000 <= nums[i] <= 5000
    nums is sorted and rotated between 1 and n times.
 */
class FindMinimumInRotatedSortedArrayII {
    fun findMin(nums: IntArray): Int {
        val length = nums.size
        if (length == 1) {
            return nums[0]
        } else if (length == 2) {
            return if (nums[0] < nums[1]) nums[0] else nums[1]
        }

        var left = 0
        var right = length - 1

        while (left < right) {
            val mid = left + ((right - left) shr 1)
            when {
                nums[mid] < nums[right] -> {
                    right = mid
                }

                nums[mid] > nums[right] -> {
                    left = mid + 1
                }

                else -> {
                    right--
                }
            }
        }

        return nums[left]
    }
}