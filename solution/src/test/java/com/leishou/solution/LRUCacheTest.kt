package com.leishou.solution

import org.junit.Test
import kotlin.test.assertEquals

class LRUCacheTest {
    @Test
    fun testExample1() {
        val lRUCache = LRUCache(2)
        lRUCache.put(1, 1) // cache is {1=1}
        lRUCache.put(2, 2) // cache is {1=1, 2=2}
        assertEquals(1, lRUCache.get(1))
        lRUCache.put(3, 3) // LRU key was 2, evicts key 2, cache is {1=1, 3=3}
        assertEquals(-1, lRUCache.get(2))
        lRUCache.put(4, 4) // LRU key was 1, evicts key 1, cache is {4=4, 3=3}
        assertEquals(-1, lRUCache.get(1)) // return -1 (not found)
        assertEquals(3, lRUCache.get(3)) // return 3
        assertEquals(4, lRUCache.get(4)) // return 4
    }

    @Test
    fun testExample2() {
        val lRUCache = LRUCache(2)
        lRUCache.put(1, 0)
        lRUCache.put(2, 2)
        assertEquals(0, lRUCache.get(1))
        lRUCache.put(3, 3)
        assertEquals(-1, lRUCache.get(2))
        lRUCache.put(4, 4)
        assertEquals(-1, lRUCache.get(1))
        assertEquals(3, lRUCache.get(3))
        assertEquals(4, lRUCache.get(4))
    }

    @Test
    fun testExample3() {
        val lRUCache = LRUCache(2)
        lRUCache.put(2, 1)
        lRUCache.put(2, 2)
        assertEquals(2, lRUCache.get(2))
        lRUCache.put(1, 1)
        lRUCache.put(4, 1)
        assertEquals(-1, lRUCache.get(2))
    }
}