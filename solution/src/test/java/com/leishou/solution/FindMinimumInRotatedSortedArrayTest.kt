package com.leishou.solution

import org.junit.Test
import kotlin.test.assertEquals

class FindMinimumInRotatedSortedArrayTest {
    @Test
    fun testExample1() {
        val nums = intArrayOf(3, 4, 5, 1, 2)
        assertEquals(1, FindMinimumInRotatedSortedArray().findMin(nums))
    }

    @Test
    fun testExample2() {
        val nums = intArrayOf(4, 5, 6, 7, 0, 1, 2)
        assertEquals(0, FindMinimumInRotatedSortedArray().findMin(nums))
    }

    @Test
    fun testExample3() {
        val nums = intArrayOf(11, 13, 15, 17)
        assertEquals(11, FindMinimumInRotatedSortedArray().findMin(nums))
    }
}