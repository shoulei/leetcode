package com.leishou.solution

import org.junit.Test
import kotlin.test.assertContentEquals
import kotlin.test.assertEquals

class RouterTest {
    @Test
    fun testExample1() {
        val router = Router(3)
        assertEquals(true, router.addPacket(1, 4, 90))
        assertEquals(true, router.addPacket(2, 5, 90))
        // This is a duplicate packet. Return False.
        assertEquals(false, router.addPacket(1, 4, 90))
        assertEquals(true, router.addPacket(3, 5, 95))
        // Packet is added, [1, 4, 90] is removed as number of packets exceeds memoryLimit.
        // Return True.
        assertEquals(true, router.addPacket(4, 5, 105))
        // Return [2, 5, 90] and remove it from router.
        assertContentEquals(intArrayOf(2, 5, 90), router.forwardPacket())
        assertEquals(true, router.addPacket(5, 2, 110))
        // The only packet with destination 5 and timestamp in the inclusive range [100, 110] is
        // [4, 5, 105]. Return 1.
        assertEquals(1, router.getCount(5, 100, 110))
    }
}