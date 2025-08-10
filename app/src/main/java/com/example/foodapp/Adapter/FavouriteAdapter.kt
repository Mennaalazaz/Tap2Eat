package com.example.foodapp.Adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.foodapp.Domain.Foods
import com.example.foodapp.databinding.ViewholderFavouriteBinding

class FavouriteAdapter ( private val items: MutableList<Foods>, private val onRemoveClick: (Foods) -> Unit): RecyclerView.Adapter<FavouriteAdapter.ViewHolder>() {

    inner class ViewHolder(val binding: ViewholderFavouriteBinding) : RecyclerView.ViewHolder(binding.root){

        fun bind(item: Foods) {
            binding.title.text = item.Title
            binding.price.text = "$ ${item.Price}"

            Glide.with(itemView.context)
                .load(item.ImagePath)
                .centerCrop()
                .into(binding.image)


            binding.removeBtn.setOnClickListener {
                items.removeAt(adapterPosition) // Remove the item from the list
                notifyItemRemoved(adapterPosition) // Update the adapter
                onRemoveClick(item) // Notify the activity about the removed item
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ViewholderFavouriteBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.bind(items[position])
    }

    override fun getItemCount() = items.size

}