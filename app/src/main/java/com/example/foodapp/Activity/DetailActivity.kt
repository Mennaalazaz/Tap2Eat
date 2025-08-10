package com.example.foodapp.Activity

import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import com.bumptech.glide.Glide
import com.example.foodapp.Domain.Foods
import com.example.foodapp.databinding.ActivityDetailBinding
import com.example.foodapp.Helper.CartManager
import com.example.foodapp.Helper.FavouriteManager

class DetailActivity : BaseActivity() {
    private lateinit var binding: ActivityDetailBinding
    private lateinit var obj: Foods


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Get the Food object from the intent
        obj = intent.getSerializableExtra("obj") as Foods

        // Set up the UI elements with the Food object data
        getIntentExtra()

    }

    fun getIntentExtra(){
            binding.back.setOnClickListener { onBackPressed() }
            Glide.with(this).load(obj.ImagePath).into(binding.image)
            binding.title.text = obj.Title
            binding.price.text = "$ ${obj.Price}"
            binding.details.text = obj.Description
            binding.ratingBar.rating = obj.Star.toFloat()
            binding.rateTxt.text = "${obj.Star} rating"
            binding.time.text = "${obj.TimeValue} min"
            binding.totalprice.text = "$ ${obj.Price*obj.quantity}"
            binding.counter.text = obj.quantity.toString()

        binding.plus.setOnClickListener {
            obj.quantity++
            binding.counter.text = obj.quantity.toString()
            binding.totalprice.text = "$ ${obj.Price*obj.quantity}"
        }

        binding.minus.setOnClickListener {
            if (obj.quantity > 1) {
                obj.quantity--
                binding.counter.text = obj.quantity.toString()
                binding.totalprice.text = "$ ${obj.Price*obj.quantity}"
            }
        }

        binding.addToCart.setOnClickListener {
            CartManager.addItem(obj)
            Toast.makeText(this, "added to cart", Toast.LENGTH_SHORT).show()
        }

        binding.love.setOnClickListener {
            if (!obj.isFavorite) {
                obj.isFavorite = true
                binding.love.setImageResource(android.R.drawable.star_big_on)
                // Add the food to the favourite list
                FavouriteManager.addItem(obj)
                Toast.makeText(this, "added to favourite", Toast.LENGTH_SHORT).show()
            } else {
                obj.isFavorite = false
                binding.love.setImageResource(android.R.drawable.star_big_off)
                // Remove the food from the favourite list
                FavouriteManager.removeItem(obj)
                Toast.makeText(this, "removed from favourite", Toast.LENGTH_SHORT).show()
            }
        }

    }
}