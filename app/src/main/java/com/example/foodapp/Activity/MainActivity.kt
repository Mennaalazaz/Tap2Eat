package com.example.foodapp.Activity

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.view.View
import androidx.activity.enableEdgeToEdge
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.foodapp.Adapter.BestFoodAdapter
import com.example.foodapp.Adapter.ChooseCategoryAdapter
import com.example.foodapp.Domain.Category
import com.example.foodapp.Domain.Foods
import com.example.foodapp.Helper.CartManager
import com.example.foodapp.databinding.ActivityMainBinding
import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.Query
import com.google.firebase.database.ValueEventListener

class MainActivity : BaseActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var query: Query

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // set welcome message to user
        val email = mAuth.currentUser?.email
        val username = email?.substringBefore("@") ?: "User"
        binding.WelcomeName.text = "Welcome\n$username"

        CartManager.loadCartFromFirebase{
        }

        // set click listener for cart button
        binding.cart.setOnClickListener {
            startActivity(Intent(this, CartActivity::class.java))
        }
        // set click listener for favourite button
        binding.favourite.setOnClickListener {
            startActivity(Intent(this, FavouriteActivity::class.java))
        }

        // set click listener for exit button
        binding.exit.setOnClickListener {
            mAuth.signOut() // sign out user
            finish() // finish activity
        }

        // initialize best food recycler view
        inti_BestFood()
        // set click listener for best food view all button
        binding.bestFoodViewAll.setOnClickListener {
            bestFoodViewAll()
        }

        // initialize category recycler view
        inti_ChooseCategory()


    }


    fun inti_BestFood() {
        val myRef = database.getReference("Foods")
        val bestFoodList = ArrayList<Foods>()
        val query: Query = myRef.orderByChild("BestFood").equalTo(true)

        binding.progressBarBestFood.visibility = View.VISIBLE // show progress bar while loading data


        // adapter for best food recycler view and set layout manager to horizontal
        val adapter = BestFoodAdapter(bestFoodList)
        binding.recyclerViewBestFood.layoutManager = LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false)
        binding.recyclerViewBestFood.adapter = adapter

        // add value event listener to query to get data from firebase
        query.addValueEventListener(object : ValueEventListener {
            override fun onDataChange(dataSnapshot: DataSnapshot) {
                bestFoodList.clear() // clear list before adding new data
                for (snapshot in dataSnapshot.children) { // loop through data and add to list
                    val food = snapshot.getValue(Foods::class.java) // get food object from firebase
                    if (food != null) {
                        bestFoodList.add(food) // add food object to list
                    }
                }
                adapter.notifyDataSetChanged() // Notify the adapter that the data has changed
                binding.progressBarBestFood.visibility = View.GONE
            }

            override fun onCancelled(error: DatabaseError) {
                Log.w(TAG, "Failed to read value.", error.toException())
                binding.progressBarBestFood.visibility = View.GONE
            }
        })
    }


    fun inti_ChooseCategory() {
        val myRef = database.getReference("Category")
        val CategoryList = ArrayList<Category>()

        binding.progressBarCategory.visibility = View.VISIBLE // show progress bar while loading data


        // adapter for best food recycler view and set layout manager to horizontal
        val adapter = ChooseCategoryAdapter(CategoryList)
        binding.recyclerViewCategory.layoutManager = GridLayoutManager(this, 4)
        binding.recyclerViewCategory.adapter = adapter


        // add value event listener to query to get data from firebase
        myRef.addValueEventListener(object : ValueEventListener {
            override fun onDataChange(dataSnapshot: DataSnapshot) {
                CategoryList.clear()
                for (snapshot in dataSnapshot.children) {
                    val cat = snapshot.getValue(Category::class.java)
                    if (cat != null) {
                        CategoryList.add(cat)
                    }
                }
                adapter.notifyDataSetChanged() // Notify the adapter that the data has changed
                binding.progressBarCategory.visibility = View.GONE
            }

            override fun onCancelled(error: DatabaseError) {
                Log.w(TAG, "Failed to read value.", error.toException())
                binding.progressBarCategory.visibility = View.GONE
            }
        })
    }

    fun bestFoodViewAll() {
        val intent = Intent(this, ListFoodsActivity::class.java)
        intent.putExtra("CategoryId", 0)
        intent.putExtra("CategoryName", "Best Food")
        startActivity(intent)
    }




}