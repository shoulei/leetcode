package com.leishou.solution

import com.leishou.solution.utils.NestedInteger

/*
    You are given a nested list of integers nestedList. Each element is either an integer or a
    list whose elements may also be integers or other lists. Implement an iterator to flatten it.

    Implement the NestedIterator class:
    1, NestedIterator(List<NestedInteger> nestedList) Initializes the iterator with the nested
    list nestedList.
    2, int next() Returns the next integer in the nested list.
    3, boolean hasNext() Returns true if there are still some integers in the nested list and
    false otherwise.

    Your code will be tested with the following pseudocode:
    initialize iterator with nestedList
    res = []
    while iterator.hasNext()
        append iterator.next() to the end of res
    return res

    If res matches the expected flattened list, then your code will be judged as correct.

    1 <= nestedList.length <= 500
    The values of the integers in the nested list is in the range [-10^6, 10^6].
 */
class NestedIterator(nestedList: List<NestedInteger>) {
    private val stack = ArrayDeque<Iterator<NestedInteger>>()
    private var nextValue: Int? = null

    init {
        stack.addLast(nestedList.iterator())
    }

    fun next(): Int {
        if (!hasNext())
            throw NoSuchElementException()

        val result = nextValue!!
        nextValue = null
        return result
    }

    fun hasNext(): Boolean {
        if (nextValue != null)
            return true

        while (stack.isNotEmpty()) {
            val iterator = stack.last()
            if (!iterator.hasNext()) {
                stack.removeLast()
                continue
            }

            val nested = iterator.next()
            if (nested.isInteger()) {
                nextValue = nested.getInteger()
                return true
            }

            stack.addLast(nested.getList()!!.iterator())
        }

        return false
    }
}