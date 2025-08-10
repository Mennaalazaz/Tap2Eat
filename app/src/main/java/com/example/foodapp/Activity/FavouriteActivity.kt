package com.example.foodapp.Activity

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.foodapp.Adapter.FavouriteAdapter
import com.example.foodapp.Domain.Foods
import com.example.foodapp.Helper.FavouriteManager
import com.example.foodapp.R
import com.example.foodapp.databinding.ActivityFavouriteBinding

class FavouriteActivity : AppCompatActivity() {
    private lateinit var  binding : ActivityFavouriteBinding

    private val favouriteManager =  FavouriteManager


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_favourite)

        binding = ActivityFavouriteBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.back.setOnClickListener {
            finish()
        }


        val adapter = FavouriteAdapter(favouriteManager.getItems(), onRemoveClick = { food -> favouriteManager.removeItem(food) })
        binding.favRecyclerView.layoutManager = LinearLayoutManager(this)
        binding.favRecyclerView.adapter = adapter

    }
}