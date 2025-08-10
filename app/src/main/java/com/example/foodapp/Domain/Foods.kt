package com.example.foodapp.Domain

import java.io.Serializable

class Foods  (
    var BestFood: Boolean=false,
    var CategoryId: Int=0,
    var Description: String?=null,
    var Id: Int=0,
    var ImagePath: String?=null,
    var LocationId: Int=0,
    var  Price: Double=0.0,
    var PriceId: Int=0,
    var Star: Double=0.0,
    var TimeId: Int=0,
    var TimeValue: Int=0,
    var Title: String?=null,
    var quantity: Int =1,
    var isFavorite: Boolean = false

): Serializable { // Serializable interface is used to make an object serializable so that it can be passed between activities


}
