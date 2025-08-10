package com.example.foodapp

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.foodapp.Domain.Foods
import com.example.foodapp.databinding.ViewholderCartBinding
import com.example.foodapp. Helper.CartManager

class CartAdapter(private val cartItems: List<Foods>, private val listener: OnCartChangeListener) : RecyclerView.Adapter<CartAdapter.CartViewHolder>() {

    interface OnCartChangeListener { // Interface for handling cart changes in the activity (to update the total price)
        fun onCartUpdated()
    }
    inner class CartViewHolder(val binding: ViewholderCartBinding) :
        RecyclerView.ViewHolder(binding.root) {
        fun bind(item: Foods) {
            Glide.with(binding.root.context)
                .load(item.ImagePath)
                .into(binding.image)

            binding.title.text = item.Title
            binding.price.text = "$${item.Price}"
            binding.counter.text = item.quantity.toString()

            // Calculate and set the total price for the item
            val totalPrice = item.Price * item.quantity
            binding.totalPrice.text = "$${totalPrice}"

            // Remove item from cart
            binding.removeBtn.setOnClickListener {
                CartManager.removeItem(item)
                notifyItemRemoved(adapterPosition) // Update the adapter after removing an item
                listener.onCartUpdated() // tell activity to update total
            }

            binding.plus.setOnClickListener {
                item.quantity++
                binding.counter.text = item.quantity.toString()
                binding.totalPrice.text = "$${item.Price * item.quantity}"
                listener.onCartUpdated() // tell activity to update total
            }

            binding.minus.setOnClickListener {
                if (item.quantity > 1) {
                    item.quantity--
                    binding.counter.text = item.quantity.toString()
                    binding.totalPrice.text = "$${item.Price * item.quantity}"
                    listener.onCartUpdated() // tell activity to update total
                }
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CartViewHolder {
        val binding = ViewholderCartBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return CartViewHolder(binding)
    }

    override fun onBindViewHolder(holder: CartViewHolder, position: Int) {
        holder.bind(cartItems[position])
    }

    override fun getItemCount(): Int = cartItems.size
}
