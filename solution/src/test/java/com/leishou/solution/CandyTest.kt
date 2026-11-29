package com.leishou.solution

import org.junit.Test
import kotlin.test.assertEquals

class CandyTest {
    @Test
    fun testExample1() {
        assertEquals(5, Candy().candy(intArrayOf(1, 0, 2)))
    }

    @Test
    fun testExample2() {
        assertEquals(4, Candy().candy(intArrayOf(1, 2, 2)))
    }

    @Test
    fun testExample3() {
        assertEquals(18, Candy().candy(intArrayOf(1, 6, 10, 8, 7, 3, 2)))
    }

    @Test
    fun testExample4() {
        assertEquals(7, Candy().candy(intArrayOf(1, 3, 2, 2, 1)))
    }

    @Test
    fun testExample5() {
        assertEquals(11, Candy().candy(intArrayOf(1, 3, 4, 5, 2)))
    }

    @Test
    fun testExample6() {
        assertEquals(47, Candy().candy(intArrayOf(1, 2, 3, 5, 4, 3, 2, 1, 4, 3, 2, 1, 3, 2,
            1, 1, 2, 3, 4)))
    }
}