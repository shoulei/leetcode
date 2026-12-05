package com.leishou.solution

import org.junit.Test
import kotlin.test.assertEquals

class FindMinimumInRotatedSortedArrayIITest {
    @Test
    fun testExample1() {
        val nums = intArrayOf(1, 3, 5)
        assertEquals(1, FindMinimumInRotatedSortedArrayII().findMin(nums))
    }

    @Test
    fun testExample2() {
        val nums = intArrayOf(2, 2, 2, 0, 1)
        assertEquals(0, FindMinimumInRotatedSortedArrayII().findMin(nums))
    }

    @Test
    fun testExample3() {
        val nums = intArrayOf(3, 1, 3, 3)
        assertEquals(1, FindMinimumInRotatedSortedArrayII().findMin(nums))
    }

    @Test
    fun testExample4() {
        val nums = intArrayOf(1, 2, 2, 2, 2, 0)
        assertEquals(0, FindMinimumInRotatedSortedArrayII().findMin(nums))
    }

    @Test
    fun testExample5() {
        val nums = intArrayOf(3, 3, 3, 3, 4, 0, 3)
        assertEquals(0, FindMinimumInRotatedSortedArrayII().findMin(nums))
    }
}