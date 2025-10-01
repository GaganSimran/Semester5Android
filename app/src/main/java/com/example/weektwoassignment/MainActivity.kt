package com.example.weektwoassignment

import android.os.Bundle

import androidx.appcompat.app.AppCompatActivity

import com.example.weektwoassignment.databinding.ActivityMainBinding


class MainActivity : AppCompatActivity() {


    private lateinit var binding: ActivityMainBinding
    //Keep it simple stew
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        //Nav Binding
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
    }

}