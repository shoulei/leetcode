package com.leishou.solution

import kotlin.jvm.Throws

/*
    Design a stack-like data structure to push elements to the stack and pop the most frequent
    element from the stack.
    Implement the FreqStack class:
    1, FreqStack() constructs an empty frequency stack.
    2, void push(int val) pushes an integer val onto the top of the stack.
    3, int pop() removes and returns the most frequent element in the stack.
        If there is a tie for the most frequent element, the element closest to the stack's top is
    removed and returned.

    0 <= val <= 10^9
    At most 2 * 10^4 calls will be made to push and pop.
    It is guaranteed that there will be at least one element in the stack before calling pop.
 */
class FreqStack() {
    // this key can be save to: countToBucket[1]...countToBucket[count] buckets
    private val keyToCount= HashMap<Int, Int>()
    private val countToBucket = ArrayList<Bucket>()
    fun push(`val`: Int) {
        val count = keyToCount[`val`]
        val newCount = (count?: 0) + 1
        while (newCount > countToBucket.size) {
            countToBucket.add(Bucket(countToBucket.size + 1))
        }

        val bucket = countToBucket[newCount - 1]!!
        bucket.data.push(`val`)
        keyToCount[`val`] = newCount
    }

    fun pop(): Int {
        if (countToBucket.isEmpty())
            throw NoSuchElementException()

        val bucket = countToBucket.last()
        val count = bucket.count
        val key = bucket.data.pop()
        if (count == 1) {
            keyToCount.remove(key)
        } else {
            keyToCount[key] = count - 1
        }

        if (bucket.data.isEmpty()) {
            countToBucket.removeLast()
        }

        return key
    }

    class Bucket(val count: Int) {
        val data = Stack(64)
    }

    class Stack(initialCapacity: Int) {
        private var capacity = initialCapacity
        private var array = IntArray(capacity)
        private var top: Int = -1

        fun push(int: Int) {
            if (top >= capacity - 1) {
                capacity *= 2
                array = array.copyInto(IntArray(capacity * 2))
            }

            array[++top] = int
        }

        fun pop(): Int {
            if (top < 0)
                throw NoSuchElementException()

            return array[top--]
        }

        fun isEmpty() = top < 0
    }
}