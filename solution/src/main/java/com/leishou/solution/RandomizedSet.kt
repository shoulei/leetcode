package com.leishou.solution

import kotlin.random.Random

/*
    Implement the RandomizedSet class:

    1, RandomizedSet() Initializes the RandomizedSet object.
    2, bool insert(int val) Inserts an item val into the set if not present. Returns true if the
    item was not present, false otherwise.
    3, bool remove(int val) Removes an item val from the set if present. Returns true if the item
    was present, false otherwise.
    4, int getRandom() Returns a random element from the current set of elements (it's guaranteed
    that at least one element exists when this method is called). Each element must have the same
    probability of being returned.

    You must implement the functions of the class such that each function works in average O(1) time
    complexity.

    -2^31 <= val <= 2^31 - 1
    At most 2 * 10^5 calls will be made to insert, remove, and getRandom.
    There will be at least one element in the data structure when getRandom is called.
 */
class RandomizedSet() {
    private var array = IntArray(1024)
    // value:position in array
    private val positionMap = HashMap<Int, Int>()
    private var top = 0
    fun insert(`val`: Int): Boolean {
        if (positionMap.contains(`val`))
            return false

        val size = array.size
        if (top >= size - 1) {
            array = array.copyOf(size * 2)
        }

        positionMap[`val`] = top
        array[top++] = `val`
        return true
    }

    fun remove(`val`: Int): Boolean {
        val pos = positionMap[`val`]?: return false

        val lastIndex = top - 1
        val last = array[lastIndex]
        if (pos != lastIndex) {
            array[pos] = last
            positionMap[last] = pos
        }

        positionMap.remove(`val`)
        top--
        return true
    }

    fun getRandom(): Int {
        return array[Random.nextInt(top)]
    }
}