package com.leishou.solution

import android.graphics.Bitmap.Config

/*
    Design a data structure to store the strings' count with the ability to return the strings with
    minimum and maximum counts.
    Implement the AllOne class:
    1, AllOne() Initializes the object of the data structure.
    2, inc(String key) Increments the count of the string key by 1. If key does not exist in the
    data structure, insert it with count 1.
    3, dec(String key) Decrements the count of the string key by 1. If the count of key is 0 after
    the decrement, remove it from the data structure. It is guaranteed that key exists in the data
    structure before the decrement.
    4, getMaxKey() Returns one of the keys with the maximal count. If no element exists, return an
    empty string "".
    5, getMinKey() Returns one of the keys with the minimum count. If no element exists, return an
    empty string "".

    Note that each function must run in O(1) average time complexity.

    1 <= key.length <= 10
    key consists of lowercase English letters.
    It is guaranteed that for each call to dec, key is existing in the data structure.
    At most 5 * 10^4 calls will be made to inc, dec, getMaxKey, and getMinKey.
 */
class AllOne {
    private val keyToNode = HashMap<String, Node<KeyCount?>>()
    private val countToNodeList = HashMap<Int, NodeList<KeyCount?>>()
    private val countToCountNode = HashMap<Int, Node<Int?>>()
    private val countsList = NodeList<Int?>()
    fun inc(key: String) {
        var node = keyToNode[key]
        if (node == null) {
            node = Node(KeyCount(key))
            keyToNode[key] = node
            var countNode = countToCountNode[1]
            if (countNode == null) {
                countToNodeList[1] = NodeList()
                countToNodeList[1]!!.addAfter(node)
                countNode = Node(1)
                countToCountNode[1] = countNode
                countsList.addAfter(countNode)
            } else {
                countToNodeList[1]!!.addAfter(node)
            }
        } else {
            val oldCount = node.value!!.count
            val newCount = oldCount + 1
            node.value!!.count = newCount
            val oldCountNode = countToCountNode[oldCount]!!
            var newCountNode = countToCountNode[newCount]
            val oldList = countToNodeList[oldCount]!!
            oldList.remove(node)
            if (newCountNode == null) {
                countToNodeList[newCount] = NodeList()
                // here remove from oldList already
                countToNodeList[newCount]!!.addAfter(node)
                newCountNode = Node(newCount)
                countToCountNode[newCount] = newCountNode
                countsList.addAfter(newCountNode, oldCountNode)
            } else {
                countToNodeList[newCount]!!.addAfter(node)
            }

            if (oldList.isEmpty()) {
                countToNodeList.remove(oldCount)
                countsList.remove(oldCountNode)
                countToCountNode.remove(oldCount)
            }
        }
    }

    fun dec(key: String) {

        val node = keyToNode[key]?: return
        val oldCount = node.value!!.count
        val oldList = countToNodeList[oldCount]!!
        oldList.remove(node)
        val newCount = oldCount - 1
        val oldCountNode = countToCountNode[oldCount]!!
        if (newCount > 0) {
            node.value.count = newCount
            var newCountNode = countToCountNode[newCount]
            if (newCountNode == null) {
                newCountNode = Node(newCount)
                countToCountNode[newCount] = newCountNode
                countsList.addAfter(newCountNode, oldCountNode.prev!!)
                countToNodeList[newCount] = NodeList()
                countToNodeList[newCount]!!.addAfter(node)
            } else {
                countToNodeList[newCount]!!.addAfter(node)
            }
        } else {
            keyToNode.remove(key)
        }

        if (oldList.isEmpty()) {
            countToCountNode.remove(oldCount)
            countsList.remove(oldCountNode)
        }
    }

    fun getMaxKey(): String {
        val max = countsList.last()
        return if (max != null) countToNodeList[max]?.first()?.key ?: "" else ""
    }

    fun getMinKey(): String {
        val min = countsList.first()
        return if (min != null) countToNodeList[min]?.first()?.key ?: "" else ""
    }

    class NodeList<T> {
        private val dummyHead = Node<T?>(null)
        private val dummyTail = Node<T?>(null)
        private var size = 0

        init {
            dummyHead.next = dummyTail
            dummyTail.prev = dummyHead
        }

        fun addAfter(node: Node<T?>, prev: Node<T?> = dummyHead) {
            prev.next!!.prev = node
            node.next = prev.next
            node.prev = prev
            prev.next = node
            size++
        }

        fun remove(node: Node<T>) {
            val nodePrev = node.prev!!
            val nodeAfter = node.next!!
            nodePrev.next = nodeAfter
            nodeAfter.prev = nodePrev
            node.prev = null
            node.next = null
            size--
        }

        fun isEmpty() = size <= 0

        fun first() = dummyHead.next?.value
        fun last() = dummyTail.prev?.value
    }

    class Node<T>(val value: T) {
        var next: Node<T>? = null
        var prev: Node<T>? = null
    }

    class KeyCount(val key: String, var count: Int = 1)
}