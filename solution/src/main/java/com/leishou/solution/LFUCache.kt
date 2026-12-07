package com.leishou.solution

/*
    Design and implement a data structure for a Least Frequently Used (LFU) cache.
    Implement the LFUCache class:
    1, LFUCache(int capacity) Initializes the object with the capacity of the data structure.
    2, int get(int key) Gets the value of the key if the key exists in the cache. Otherwise,
       returns -1.
    3, void put(int key, int value) Update the value of the key if present, or inserts the key
    if not already present. When the cache reaches its capacity, it should invalidate and remove
    the least frequently used key before inserting a new item. For this problem, when there is a
    tie (i.e., two or more keys with the same frequency), the least recently used key would be
    invalidated.

    To determine the least frequently used key, a use counter is maintained for each key in the
    cache. The key with the smallest use counter is the least frequently used key.

    When a key is first inserted into the cache, its use counter is set to 1 (due to the put
    operation). The use counter for a key in the cache is incremented either a get or put operation
    is called on it.
    The functions get and put must each run in O(1) average time complexity.

    1 <= capacity <= 10^4
    0 <= key <= 105
    0 <= value <= 10^9
    At most 2 * 10^5 calls will be made to get and put.
 */
class LFUCache(private val capacity: Int) {
    // key, value
    private val keyToNode = HashMap<Int, DoublyLinkedNode>()
    // frequency, NodeManager, the latest use insert to head
    private val frequencyToList = HashMap<Int, DoublyLinkedList>()
    private var minFrequency = Int.MAX_VALUE

    fun get(key: Int): Int {
        val node = keyToNode[key] ?: return -1
        incrementFrequency(node)
        return node.value
    }

    fun put(key: Int, value: Int) {
        if (capacity == 0)
            return

        val node = keyToNode[key]
        if (node != null) {
            node.value = value
            incrementFrequency(node)
            return
        }

        if (keyToNode.size == capacity) {
            val list = frequencyToList[minFrequency]
            val evictNode = list?.peekLast()!!
            list.remove(evictNode)
            keyToNode.remove(evictNode.key)
        }

        val newNode = DoublyLinkedNode(key, value)
        frequencyToList.getOrPut(1) {
            DoublyLinkedList()
        }.addFirst(newNode)

        keyToNode[key] = newNode
        minFrequency = 1
    }

    private fun incrementFrequency(node: DoublyLinkedNode) {
        val oldFreq = node.frequency
        val oldList = frequencyToList[oldFreq]!!
        oldList.remove(node)
        if (oldList.nodeCount == 0) {
            frequencyToList.remove(oldFreq)
            if (minFrequency == oldFreq) {
                minFrequency++
            }
        }

        node.frequency++
        frequencyToList.getOrPut(node.frequency) {
            DoublyLinkedList()
        }.addFirst(node)
    }

    private class DoublyLinkedList {
        val dummyHead = DoublyLinkedNode(0)
        val dummyTail = DoublyLinkedNode(0)
        var nodeCount = 0

        init {
            dummyHead.next = dummyTail
            dummyTail.previous = dummyHead
        }

        fun remove(node: DoublyLinkedNode) {
            node.previous!!.next = node.next
            node.next!!.previous = node.previous
            nodeCount--
        }

        fun addFirst(node: DoublyLinkedNode) {
            node.next = dummyHead.next
            node.previous = dummyHead
            dummyHead.next = node
            node.next!!.previous = node
            nodeCount++
        }

        fun peekLast(): DoublyLinkedNode? {
            return if (nodeCount > 0) dummyTail.previous else null
        }
    }

    private class DoublyLinkedNode(val key: Int, var value: Int = -1, var frequency: Int = 1) {
        var next: DoublyLinkedNode? = null
        var previous: DoublyLinkedNode? = null
    }
}