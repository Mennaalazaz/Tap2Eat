package com.example.foodapp.Activity

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.foodapp.CartAdapter
import com.example.foodapp.databinding.ActivityCartBinding
import com.example.foodapp. Helper.CartManager

class CartActivity : AppCompatActivity(), CartAdapter.OnCartChangeListener {

    private lateinit var binding: ActivityCartBinding
    private lateinit var adapter: CartAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityCartBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Set up RecyclerView
        adapter = CartAdapter(CartManager.getItems(), this)
        binding.cartRecyclerView.layoutManager = LinearLayoutManager(this)
        binding.cartRecyclerView.adapter = adapter

        // Show total price
        updateTotalPrice()

        // Back button
        binding.back.setOnClickListener {
            finish()
        }

        // Checkout button - (Clear the cart)
        binding.checkoutButton.setOnClickListener {
            CartManager.clearCart() // Clear the cart
            adapter.notifyDataSetChanged() // Update the adapter after cart changes
            updateTotalPrice() // Update the total price after clearing the cart
        }
    }

    private fun updateTotalPrice() {
        val total = CartManager.getTotalPrice()
        binding.totalPrice.text = "$%.2f".format(total)
    }

    override fun onCartUpdated() {
        adapter.notifyDataSetChanged() // Update the adapter after cart changes
        updateTotalPrice()
    }
}
