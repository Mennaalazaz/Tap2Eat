package com.example.foodapp.Domain

class Price(
    var Id: Int = 0,
    var Value: String? = null
) {
    override fun toString(): String = Value.toString()
}