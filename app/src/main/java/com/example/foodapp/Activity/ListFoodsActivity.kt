package com.example.foodapp.Activity

import android.os.Bundle
import android.util.Log
import android.view.View
import androidx.activity.enableEdgeToEdge
import androidx.recyclerview.widget.GridLayoutManager
import com.example.foodapp.Adapter.ListFoodAdapter
import com.example.foodapp.Domain.Foods
import com.example.foodapp.R
import com.example.foodapp.databinding.ActivityListFoodsBinding
import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.database.Query
import com.google.firebase.database.ValueEventListener

class ListFoodsActivity : BaseActivity() {
    private var categoryId  = 0
    private var categoryName: String? =null

    private lateinit var binding: ActivityListFoodsBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        binding = ActivityListFoodsBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.back.setOnClickListener {
            onBackPressed() // go back to previous activity
        }


        getIntentExtra() // get intent extra data from previous activity

        inti_list()  // initialize list of foods according to category or search

    }


    fun getIntentExtra(){
        categoryId = intent.getIntExtra("CategoryId", 0)
        categoryName = intent.getStringExtra("CategoryName") ?: ""
    }

    fun inti_list(){
        val database= FirebaseDatabase.getInstance()
         val ref=database.getReference("Foods")
        val foodList=ArrayList<Foods>()
        var query: Query

        binding.progressBar.visibility= View.VISIBLE // show progress bar while loading data

        binding.title.text=categoryName // set title of activity according to category or search

        if (categoryId!=0){ // if category is not all
            query= ref.orderByChild("CategoryId").equalTo(categoryId.toDouble())
        }
        else{ // if category is all then show best food
            query= ref.orderByChild("BestFood").equalTo(true)
        }

        // initialize adapter and set layout manager
        val adapter=ListFoodAdapter(foodList)
        binding.recycle.layoutManager=GridLayoutManager(this,2)
        binding.recycle.adapter=adapter


        // add value event listener to query to get data from firebase
        query.addValueEventListener(object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                foodList.clear() // clear old data before adding new
                for (foodSnapshot in snapshot.children) {
                    val food = foodSnapshot.getValue(Foods::class.java)
                    if (food != null)  foodList.add(food)
                }
                adapter.notifyDataSetChanged() // Notify the adapter that the data has changed
                binding.progressBar.visibility = View.GONE // hide progress bar after loading data
            }
            override fun onCancelled(error: DatabaseError) {
                binding.progressBar.visibility = View.GONE
                Log.e("DatabaseError", error.message)
            }

            })

        }


}