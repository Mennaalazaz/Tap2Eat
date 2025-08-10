package com.example.foodapp.Adapter

import android.content.Intent
import android.view.LayoutInflater
import android.view.ViewGroup
import com.bumptech.glide.Glide
import androidx.recyclerview.widget.RecyclerView
import com.example.foodapp.Activity.DetailActivity
import com.example.foodapp.Domain.Foods
import com.example.foodapp.databinding.ViewholderBestFoodBinding

class BestFoodAdapter(private val FoodList: List<Foods>) : RecyclerView.Adapter<BestFoodAdapter.BestFoodViewHolder>() {

    inner class BestFoodViewHolder(private val binding: ViewholderBestFoodBinding) : RecyclerView.ViewHolder(binding.root)
    {

        // responsible for binding the data to the views
           fun bind(food: Foods)
           {
               binding.title.text = food.Title
               binding.starTxt.text = food.Star.toString()
               binding.time.text = food.TimeValue.toString()+" min"
               binding.price.text = "$"+food.Price.toString()
               Glide
                   .with(binding.root.context)
                   .load(food.ImagePath)
                   .into(binding.image)
           }
    }

    // responsible for creating the view holder
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): BestFoodViewHolder{
        val binding = ViewholderBestFoodBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return BestFoodViewHolder(binding)
    }

    // responsible for binding the data to the view holder
    override fun onBindViewHolder(holder: BestFoodViewHolder, position: Int) {
       holder.bind(FoodList[position])

        // handle item click event here
        holder.itemView.setOnClickListener {
            val intent = Intent(holder.itemView.context, DetailActivity::class.java)
            intent.putExtra("obj", FoodList[position])
            holder.itemView.context.startActivity(intent)
        }
    }

    // responsible for returning the size of the list
    override fun getItemCount()= FoodList.size

}