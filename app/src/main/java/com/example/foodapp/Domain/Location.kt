package com.example.foodapp.Domain

class Location (
     var Id: Int=0,
     var loc: String?=null){

    @Override
    override fun toString(): String { // override toString() method to return a string representation of the object
        return loc.toString()
    }

}