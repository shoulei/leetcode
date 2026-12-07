package com.leishou.solution

import org.junit.Test
import kotlin.test.assertEquals

class LFUCacheTest {
    @Test
    fun testExample1() {
        val lfu = LFUCache(2)
        lfu.put(1, 1)
        lfu.put(2, 2)
        assertEquals(1, lfu.get(1))
        lfu.put(3, 3)
        assertEquals(-1, lfu.get(2))
        assertEquals(3, lfu.get(3))
        lfu.put(4, 4)
        assertEquals(-1, lfu.get(1))
        assertEquals(3, lfu.get(3))
        assertEquals(4, lfu.get(4))
    }

    @Test
    fun testExample2() {
        val lfu = LFUCache(2)
        lfu.put(2, 1)
        lfu.put(2, 2)
        assertEquals(2, lfu.get(2))
        lfu.put(1, 1)
        lfu.put(4, 1)
        assertEquals(2, lfu.get(2))
    }

    @Test
    fun testExample3() {
        val lfu = LFUCache(2)
        lfu.put(2, 1)
        lfu.put(3, 2)
        assertEquals(2, lfu.get(3))
        assertEquals(1, lfu.get(2))
        lfu.put(4, 3)
        assertEquals(1, lfu.get(2))
        assertEquals(-1, lfu.get(3))
        assertEquals(3, lfu.get(4))
    }

    @Test
    fun testExample4() {
        val lfu = LFUCache(1)
        lfu.put(1, 1)
        lfu.put(2, 2)
        lfu.put(3, 3)
        lfu.put(4, 4)
        assertEquals(-1, lfu.get(2))
    }
}