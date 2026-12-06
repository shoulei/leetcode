package com.leishou.solution

import java.util.HashMap

/*
    Design a data structure that follows the constraints of a Least Recently Used (LRU) cache.
    Implement the LRUCache class:

    1, LRUCache(int capacity) Initialize the LRU cache with positive size capacity.
    2, int get(int key) Return the value of the key if the key exists, otherwise return -1.
    3, void put(int key, int value) Update the value of the key if the key exists. Otherwise, add the
       key-value pair to the cache. If the number of keys exceeds the capacity from this operation,
       evict the least recently used key.
    The functions get and put must each run in O(1) average time complexity.

    1 <= capacity <= 3000
    0 <= key <= 10^4
    0 <= value <= 10^5
    At most 2 * 10^5 calls will be made to get and put.
 */
class LRUCache(capacity: Int) {
    private val cacheData = HashMap<Int, BiDirectLinkedNode>(capacity)
    private val dummyHead = BiDirectLinkedNode(0)
    private val dummyTail = BiDirectLinkedNode(0)
    private val maximum = capacity

    init {
        dummyHead.next = dummyTail
        dummyTail.previous = dummyHead
    }

    fun get(key: Int): Int {
        val node = cacheData[key] ?: return -1
        moveToHead(node)
        return  node.value
    }

    fun put(key: Int, value: Int) {
        val cache = cacheData[key]
        if (cache != null) {
            cache.value = value
            moveToHead(cache)
        } else {
            val node = BiDirectLinkedNode(key, value)
            cacheData[key] = node
            insertToHead(node)

            while (cacheData.size > maximum) {
                val realTail = dummyTail.previous
                cacheData.remove(realTail!!.key)
                detach(realTail)
            }
        }
    }

    private fun moveToHead(node: BiDirectLinkedNode) {
        if (node !== dummyHead.next) {
            detach(node)
            insertToHead(node)
        }
    }

    private fun insertToHead(node: BiDirectLinkedNode) {
        node.next = dummyHead.next
        node.previous = dummyHead
        dummyHead.next = node
        node.next!!.previous = node
    }

    private fun detach(node: BiDirectLinkedNode) {
        node.previous!!.next = node.next
        node.next!!.previous = node.previous
    }

    private class BiDirectLinkedNode(val key: Int, var value: Int = -1) {
        var next: BiDirectLinkedNode? = null
        var previous: BiDirectLinkedNode? = null
    }
}