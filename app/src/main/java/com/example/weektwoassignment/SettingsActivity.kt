package com.example.weektwoassignment

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.weektwoassignment.databinding.ActivitySettingsBinding


class SettingsActivity : AppCompatActivity() {
    //Viewbinding Var
    private lateinit var binding: ActivitySettingsBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        //here Set up ViewBinding

        binding = ActivitySettingsBinding.inflate(layoutInflater)
        setContentView(binding.root)

        //get the username from the Intent Extra
        val username = intent.getStringExtra("username") ?: "User"


        binding.textSettings.text = "Logged in as: $username"
    }
}