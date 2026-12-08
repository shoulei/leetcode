package com.leishou.solution.utils

interface NestedInteger {
    fun isInteger(): Boolean
    fun getInteger(): Int?
    fun setInteger(value: Int)
    fun add(ni: NestedInteger)
    fun getList(): List<NestedInteger>?
}