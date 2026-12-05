package com.leishou.solution

import org.junit.Test
import kotlin.test.assertEquals

class SearchInRotatedSortedArrayIITest {
    @Test
    fun testExample1() {
        val sol = SearchInRotatedSortedArrayII()
        assertEquals(true, sol.search(intArrayOf(2, 5, 6, 0, 0, 1, 2), 0))
    }

    @Test
    fun testExample2() {
        val sol = SearchInRotatedSortedArrayII()
        assertEquals(false, sol.search(intArrayOf(2, 5, 6, 0, 0, 1, 2), 3))
    }

    @Test
    fun testExample3() {
        val sol = SearchInRotatedSortedArrayII()
        assertEquals(true, sol.search(intArrayOf(2), 2))
    }

    @Test
    fun testExample4() {
        val sol = SearchInRotatedSortedArrayII()
        assertEquals(true, sol.search(intArrayOf(15, 16, 19, 20, 25, 1, 3, 4, 5, 7, 10, 14), 25))
    }
}