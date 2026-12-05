package com.leishou.solution

/*
    There is an integer array nums sorted in non-decreasing order (not necessarily with
    distinct values).
    Before being passed to your function, nums is rotated at an unknown pivot index k
    (0 <= k < nums.length) such that the resulting array is [nums[k], nums[k+1], ..., nums[n-1],
    nums[0], nums[1], ..., nums[k-1]] (0-indexed). For example, [0,1,2,4,4,4,5,6,6,7] might be
    rotated at pivot index 5 and become [4,5,6,6,7,0,1,2,4,4].

    Given the array nums after the rotation and an integer target, return true if target is in nums,
     r false if it is not in nums.

    You must decrease the overall operation steps as much as possible.

    1 <= nums.length <= 5000
    -10^4 <= nums[i] <= 10^4
    nums is guaranteed to be rotated at some pivot.
    -10^4 <= target <= 10^4
 */
class SearchInRotatedSortedArrayII {
    fun search(nums: IntArray, target: Int): Boolean {
        if (nums.isEmpty())
            return false

        val length = nums.size
        var left = 0
        var right = length - 1
        while (left < right) {
            val mid = left + ((right - left) shr 1)
            if (nums[left] == target || nums[right] == target || nums[mid] == target)
                return true

            when {
                nums[mid] > nums[right] -> {
                    if (target > nums[right] && target < nums[mid]) {
                        right = mid - 1
                    } else {
                        left = mid + 1
                    }
                }

                nums[mid] < nums[right] -> {
                    if (target > nums[mid] && target < nums[right]) {
                        left = mid + 1
                    } else {
                        right = mid - 1
                    }
                }

                else -> {
                    right--
                }
            }
        }

        return nums[left] == target
    }
}