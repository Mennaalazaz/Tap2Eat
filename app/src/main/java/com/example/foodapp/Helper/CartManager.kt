package com.example.foodapp.Helper


import android.util.Log
import com.example.foodapp.Domain.Foods
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.database.FirebaseDatabase

object CartManager { // Singleton class To make sure that only one instance of the class is created

    private val cartItems = mutableListOf<Foods>() // This will store all cart items

    fun saveCartToFirebase() {
        val database = FirebaseDatabase.getInstance()
        val userId = FirebaseAuth.getInstance().currentUser?.uid ?: return
        val cartRef = database.getReference("Carts").child(userId)

        val cartItemsMap = CartManager.getItems().associateBy { it.Id.toString() }  // This converts List<Foods> to Map<itemId, Foods>

        cartRef.setValue(cartItemsMap)
            .addOnSuccessListener {
                Log.d("CartSave", "Cart saved successfully!")
            }
            .addOnFailureListener {
                Log.e("CartSave", "Failed to save cart: ${it.message}")
            }
    }

    fun loadCartFromFirebase(onComplete: () -> Unit) {
        val database = FirebaseDatabase.getInstance()
        val userId = FirebaseAuth.getInstance().currentUser?.uid ?: return
        val cartRef = database.getReference("Carts").child(userId)

        cartRef.get().addOnSuccessListener { snapshot ->
            if (snapshot.exists()) {
                val cartItems = ArrayList<Foods>()
                for (itemSnapshot in snapshot.children) {
                    val food = itemSnapshot.getValue(Foods::class.java)
                    if (food != null) cartItems.add(food)
                }
                CartManager.setItems(cartItems) // You need to create this method to update your local cart
            }
            onComplete() // Call the callback when the operation is complete to update the UI
        }.addOnFailureListener {
            Log.e("CartLoad", "Failed to load cart: ${it.message}")
            onComplete()
        }
    }

    fun setItems(items: List<Foods>) {
        cartItems.clear()
        cartItems.addAll(items)
    }

    fun addItem(food: Foods) {
        val existing = cartItems.find { it.Id == food.Id }
        if (existing != null) { // if food already in cart , increase quantity
            existing.quantity += food.quantity
        } else {
            cartItems.add(food)
        }
        saveCartToFirebase()
    }


    fun removeItem(food: Foods) {
        cartItems.remove(food)
        saveCartToFirebase()
    }

    fun getItems(): List<Foods> {
        return cartItems
    }

    fun getTotalPrice(): Double {
        return cartItems.sumOf { it.Price * it.quantity }
    }

    fun clearCart() {
        cartItems.clear()
        saveCartToFirebase()
    }
}
