package com.example.labtest_002

import android.content.Intent
import android.os.Bundle
import android.util.Log
import com.google.android.material.bottomnavigation.BottomNavigationView
import androidx.appcompat.app.AppCompatActivity
import androidx.navigation.findNavController
import androidx.navigation.ui.AppBarConfiguration
import androidx.navigation.ui.setupActionBarWithNavController
import androidx.navigation.ui.setupWithNavController
import com.example.labtest_002.databinding.ActivityMainBinding
import com.example.labtest_002.diner.onboarding.DinerOnboarding01Activity

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        Log.i("MainActivity", "Saved instance state is: $savedInstanceState")
        super.onCreate(savedInstanceState)

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.registerAsDinerBtn.setOnClickListener{
            val intent = Intent(this, DinerOnboarding01Activity::class.java)
            startActivity(intent)
        }

    }
}