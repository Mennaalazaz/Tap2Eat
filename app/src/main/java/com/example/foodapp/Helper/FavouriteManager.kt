package com.example.foodapp.Helper

import com.example.foodapp.Domain.Foods

object FavouriteManager {

    private val favouriteItems = mutableListOf<Foods>()

    fun addItem(food: Foods) {
        favouriteItems.add(food)
    }

    fun removeItem(food: Foods) {
        favouriteItems.remove(food)
    }

    fun getItems(): MutableList<Foods> {
        return favouriteItems
    }


}