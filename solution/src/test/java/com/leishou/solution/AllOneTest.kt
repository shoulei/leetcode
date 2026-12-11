package com.leishou.solution

import org.junit.Test
import kotlin.test.assertEquals

class AllOneTest {
    @Test
    fun testExample1() {
        val allOne = AllOne()
        allOne.inc("hello")
        allOne.inc("hello")
        assertEquals("hello", allOne.getMaxKey())
        assertEquals("hello", allOne.getMinKey())
        allOne.inc("leet")
        assertEquals("hello", allOne.getMaxKey())
        assertEquals("leet", allOne.getMinKey())
    }

    @Test
    fun testExample2() {
        val allOne = AllOne()
        allOne.inc("a")
        allOne.inc("b")
        allOne.inc("b")
        allOne.inc("c")
        allOne.inc("c")
        allOne.inc("c")
        allOne.dec("b")
        allOne.dec("b")
        assertEquals("a", allOne.getMinKey())
        allOne.dec("a")
        assertEquals("c", allOne.getMaxKey())
        assertEquals("c", allOne.getMinKey())
    }
}