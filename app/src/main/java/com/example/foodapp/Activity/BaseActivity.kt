package com.example.foodapp.Activity

import android.os.Bundle
import android.util.Log
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.FirebaseApp

// this class is used to initialize firebase
open class BaseActivity : AppCompatActivity() {

     lateinit var mAuth: FirebaseAuth
     lateinit var database: FirebaseDatabase
    var TAG = "TAG"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        try {
            // Initialize Firebase
            FirebaseApp.initializeApp(this)

            // Initialize FirebaseAuth and FirebaseDatabase
            mAuth = FirebaseAuth.getInstance()
            database = FirebaseDatabase.getInstance()

        } catch (e: Exception) {
            Log.e(TAG, "Firebase initialization failed: ${e.message}")
        }
    }
}