package com.leishou.solution

import org.junit.Test
import kotlin.test.assertEquals

class WordBreakIITest {
    @Test
    fun testExample1() {
        val wordDict = listOf("cat", "cats", "and", "sand", "dog")
        val expected = listOf("cats and dog", "cat sand dog").sorted()
        assertEquals(expected, WordBreakII().wordBreak("catsanddog", wordDict).sorted())
    }

    @Test
    fun testExample2() {
        val wordDict = listOf("apple", "pen", "applepen", "pine", "pineapple")
        val expected = listOf("pine apple pen apple", "pineapple pen apple", "pine applepen apple").sorted()
        assertEquals(expected, WordBreakII().wordBreak("pineapplepenapple", wordDict).sorted())
    }

    @Test
    fun testExample3() {
        val wordDict = listOf("cats", "dog", "sand", "and", "cat")
        val expected = emptyList<String>().sorted()
        assertEquals(expected, WordBreakII().wordBreak("catsandog", wordDict).sorted())
    }

    @Test
    fun testExample4() {
        val wordDict = listOf("aaa", "aaaa", "a")
        val expected = listOf("a a a a a a a", "aaa a a a a", "a aaa a a a", "aaaa a a a",
            "a a aaa a a", "a aaaa a a", "a a a aaa a", "aaa aaa a", "a a aaaa a", "a a a a aaa",
            "aaa a aaa", "a aaa aaa", "aaaa aaa", "a a a aaaa", "aaa aaaa").sorted()
        assertEquals(expected, WordBreakII().wordBreak("aaaaaaa", wordDict).sorted())
    }
}