package com.leishou.solution

import org.junit.Test
import kotlin.test.assertEquals

class AuthenticationManagerTest {
    @Test
    fun testExample1() {
        val am = AuthenticationManager(5)
        am.renew("aaa", 1)
        am.generate("aaa", 2)
        assertEquals(1, am.countUnexpiredTokens(6))

        am.generate("bbb", 7)
        am.renew("aaa", 8)
        am.renew("bbb", 10)
        assertEquals(0, am.countUnexpiredTokens(15))
    }
}