package com.leishou.solution.utils

interface INestedInteger {
    fun isInteger(): Boolean
    fun getInteger(): Int?
    fun setInteger(value: Int)
    fun add(ni: NestedInteger)
    fun getList(): List<NestedInteger>?
}

class NestedInteger: INestedInteger {
    private var integer: Int?
    private val list: MutableList<NestedInteger> = mutableListOf()

    constructor(value: Int) {
        integer = value
    }

    constructor(list: List<NestedInteger>) {
        integer = null
        this.list.addAll(list)
    }

    override fun isInteger(): Boolean = integer != null

    override fun getInteger(): Int? = integer
    override fun setInteger(value: Int) {
        integer = value
    }

    override fun add(ni: NestedInteger) {
        list.add(ni)
    }

    override fun getList(): List<NestedInteger>? = list
}