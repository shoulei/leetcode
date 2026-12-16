package com.leishou.solution

import org.junit.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

class RandomizedSetTest {
    @Test
    fun testExample1() {
        val randomizedSet = RandomizedSet()
        assertEquals(true, randomizedSet.insert(1))
        assertEquals(false, randomizedSet.remove(2))
        assertEquals(true, randomizedSet.insert(2))
        val expected = setOf(1, 2)
        val actual = randomizedSet.getRandom()
        assertTrue(actual in expected, "Expected one of $expected, but got $actual")
        assertEquals(true, randomizedSet.remove(1))
        assertEquals(false, randomizedSet.insert(2))
        assertEquals(2, randomizedSet.getRandom())
    }
}