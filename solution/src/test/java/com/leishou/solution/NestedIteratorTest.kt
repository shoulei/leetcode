package com.leishou.solution

import com.leishou.solution.utils.NestedInteger
import org.junit.Test
import kotlin.test.assertEquals

class NestedIteratorTest {
    private fun ni(value: Int): NestedInteger {
        return NestedInteger(value)
    }

    private fun nl(vararg items: NestedInteger): NestedInteger {
        return NestedInteger(items.toList())
    }

    @Test
    fun testExample1() {
        val nestedList = listOf(
            nl(ni(1), ni(1)),
            ni(2),
            nl(ni(1), ni(1))
        )

        val iterator = NestedIterator(nestedList)

        assertEquals(1, iterator.next())
        assertEquals(1, iterator.next())
        assertEquals(2, iterator.next())
        assertEquals(1, iterator.next())
        assertEquals(1, iterator.next())
        assertEquals(false, iterator.hasNext())
    }

    @Test
    fun testExample2() {
        val nestedList = listOf(
            ni(1),
            nl(ni(4), nl(ni(6)))
        )

        val iterator = NestedIterator(nestedList)

        assertEquals(1, iterator.next())
        assertEquals(4, iterator.next())
        assertEquals(6, iterator.next())
        assertEquals(false, iterator.hasNext())
    }
}