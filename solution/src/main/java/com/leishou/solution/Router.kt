package com.leishou.solution

/*
    Design a data structure that can efficiently manage data packets in a network router. Each data
    packet consists of the following attributes:
    1, source: A unique identifier for the machine that generated the packet.
    2, destination: A unique identifier for the target machine.
    3, timestamp: The time at which the packet arrived at the router.

    Implement the Router class:
    Router(int memoryLimit): Initializes the Router object with a fixed memory limit.
    1, memoryLimit is the maximum number of packets the router can store at any given time.
    2, If adding a new packet would exceed this limit, the oldest packet must be removed to free
    up space.

    bool addPacket(int source, int destination, int timestamp): Adds a packet with the given
    attributes to the router.
    1, A packet is considered a duplicate if another packet with the same source, destination, and
    2, timestamp already exists in the router.
    3, Return true if the packet is successfully added (i.e., it is not a duplicate); otherwise
    return false.

    int[] forwardPacket(): Forwards the next packet in FIFO (First In First Out) order.
    1, Remove the packet from storage.
    2, Return the packet as an array [source, destination, timestamp].
    3, If there are no packets to forward, return an empty array.

    int getCount(int destination, int startTime, int endTime):
    1, Returns the number of packets currently stored in the router (i.e., not yet forwarded) that
    have the specified destination and have timestamps in the inclusive range [startTime, endTime].

    Note that queries for addPacket will be made in non-decreasing order of timestamp.

    2 <= memoryLimit <= 10^5
    1 <= source, destination <= 2 * 10^5
    1 <= timestamp <= 10^9
    1 <= startTime <= endTime <= 10^9
    At most 10^5 calls will be made to addPacket, forwardPacket, and getCount methods altogether.
    queries for addPacket will be made in non-decreasing order of timestamp.
 */
class Router(private val memoryLimit: Int) {
    private val data = ArrayDeque<Packet>(memoryLimit)
    private val map = HashMap<Int, DestinationData>(memoryLimit)

    fun addPacket(source: Int, destination: Int, timestamp: Int): Boolean {
        val item = map.getOrPut(destination) {
            DestinationData()
        }

        if (!item.addPack(source, timestamp)) {
            return false
        }

        if (data.size == memoryLimit) {
            removeFirst()
        }

        data.addLast(Packet(source, destination, timestamp))
        return true
    }

    fun forwardPacket(): IntArray {
        if (data.isEmpty())
            return intArrayOf()

        val pack = removeFirst()
        return intArrayOf(pack.source, pack.destination, pack.timestamp)
    }

    fun getCount(destination: Int, startTime: Int, endTime: Int): Int {
        return  map[destination]?.queryBetween(startTime, endTime)?: 0
    }

    private fun removeFirst(): Packet {
        val pack = data.removeFirst()
        val tree = map[pack.destination]!!
        tree.remove(pack.source, pack.timestamp)
        if (tree.isEmpty()) {
            map.remove(pack.destination)
        }

        return pack
    }

    class Packet(val source: Int, val destination: Int, val timestamp: Int)

    class DestinationData() {
        // (time shl 16) or source
        private val combinedSet = HashSet<Long>()
        // [index, time]
        private val timeStamp = ArrayDeque<Int>()

        fun addPack(source: Int, time: Int): Boolean {
            val combined = combine(source, time)
            if (!combinedSet.add(combined)) {
                return false
            }

            timeStamp.addLast(time)
            return true
        }

        fun remove(source: Int, time: Int) {
            val combined = combine(source, time)
            if (combinedSet.remove(combined)) {
                timeStamp.removeFirst()
            }
        }

        fun isEmpty() = combinedSet.isEmpty()

        fun queryBetween(startTime: Int, endTime: Int): Int {
            return queryLessOrEqual(endTime) - queryLessOrEqual(startTime - 1)
        }

        private fun queryLessOrEqual(target: Int): Int {
            val size = timeStamp.size
            var left = 0
            var right = size
            while (left < right) {
                val mid = (left + right) ushr 1
                if (timeStamp[mid] <= target) {
                    left = mid + 1
                } else {
                    right = mid
                }
            }

            return left
        }

        private fun combine(source: Int, time: Int): Long {
            return (source.toLong() shl 32) or (time.toLong() and 0xFFFFFFFFL)
        }
    }
}