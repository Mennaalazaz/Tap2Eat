package com.example.foodapp.Adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import android.content.Intent
import com.example.foodapp.Activity.ListFoodsActivity
import com.example.foodapp.Domain.Category
import com.example.foodapp.databinding.ViewholderCategoryBinding

class ChooseCategoryAdapter(private val categoryList: List<Category>) : RecyclerView.Adapter<ChooseCategoryAdapter.ChooseCategoryViewHolder>() {

    inner class ChooseCategoryViewHolder(private val binding: ViewholderCategoryBinding) : RecyclerView.ViewHolder(binding.root) {

        fun bind(cat: Category) {
            binding.title.text = cat.Name
            val resourceId = this.itemView.context.resources.getIdentifier(cat.ImagePath, "drawable", this.itemView.context.packageName)
            binding.image.setImageResource(resourceId)
        }

    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ChooseCategoryViewHolder {
        val binding = ViewholderCategoryBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ChooseCategoryViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ChooseCategoryViewHolder, position: Int) {
        holder.bind(categoryList[position])

        // Handle item click event to open ListFoodsActivity with the selected category
        holder.itemView.setOnClickListener {
            val intent = Intent(holder.itemView.context, ListFoodsActivity::class.java)
            intent.putExtra("CategoryId", categoryList[position].Id)
            intent.putExtra("CategoryName", categoryList[position].Name)
            holder.itemView.context.startActivity(intent)
        }
    }

    override fun getItemCount() = categoryList.size
}
