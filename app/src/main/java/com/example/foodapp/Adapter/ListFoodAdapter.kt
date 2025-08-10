package com.example.foodapp.Adapter

import android.content.Intent
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.foodapp.Activity.DetailActivity
import com.example.foodapp.Domain.Foods
import com.example.foodapp.databinding.ViewholderListFoodBinding

class ListFoodAdapter(private val foodList: List<Foods>) : RecyclerView.Adapter<ListFoodAdapter.ViewHolder>() {

    inner class ViewHolder(private val binding: ViewholderListFoodBinding) : RecyclerView.ViewHolder(binding.root) {
        fun bind(food: Foods) {
            binding.title.text = food.Title
            binding.time.text = "${food.TimeValue} min"
            binding.price.text = "$ ${food.Price}"
            binding.star.text = food.Star.toString()

            Glide.with(itemView.context)
                .load(food.ImagePath)
                .centerCrop()
                .into(binding.image)
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ViewholderListFoodBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.bind(foodList[position])

        holder.itemView.setOnClickListener {
            // Handle item click event here to navigate to DetailActivity
            val intent = Intent(holder.itemView.context, DetailActivity::class.java)
            intent.putExtra("obj", foodList[position])
            holder.itemView.context.startActivity(intent)
        }
    }

    override fun getItemCount() = foodList.size

}