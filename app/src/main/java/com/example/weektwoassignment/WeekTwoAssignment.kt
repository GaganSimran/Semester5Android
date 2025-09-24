package com.example.weektwoassignment

import android.os.Bundle
import android.widget.Toast
import com.google.android.material.snackbar.Snackbar
import androidx.appcompat.app.AppCompatActivity
import androidx.navigation.findNavController
import androidx.navigation.ui.AppBarConfiguration
import androidx.navigation.ui.navigateUp
import androidx.navigation.ui.setupActionBarWithNavController
import com.example.weektwoassignment.databinding.ActivityWeekTwoAssignmentBinding

class WeekTwoAssignment : AppCompatActivity() {

    private lateinit var appBarConfiguration: AppBarConfiguration
    private lateinit var binding: ActivityWeekTwoAssignmentBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityWeekTwoAssignmentBinding.inflate(layoutInflater)
        setContentView(binding.root)


        binding.btnLogin.setOnClickListener {

            val email = binding.etEmail.text.toString().trim()
            val password = binding.etPassword.text.toString().trim()

            if (email.isNotEmpty() && password.isNotEmpty()) {


                //
                Snackbar.make(binding.root, "Login Successful", Snackbar.LENGTH_SHORT).show()
            } else {
                Snackbar.make(
                    binding.root, "Login Unsuccessful! Please enter email and password", Snackbar.LENGTH_SHORT).show()
            }
        }
    }
}
