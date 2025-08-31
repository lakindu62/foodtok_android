package com.example.labtest_002.diner.onboarding

import android.content.Intent
import android.os.Bundle
import android.util.Log
import androidx.appcompat.app.AppCompatActivity
import com.example.labtest_002.databinding.ActivityDinerOnboarding01Binding

class DinerOnboarding01Activity : AppCompatActivity() {

    private lateinit var binding: ActivityDinerOnboarding01Binding

    //ageage
    override fun onCreate(savedInstanceState: Bundle?) {
        Log.i("DinerOnboarding01Activity", "DinerOnboarding01Activity-Saved instance state is: $savedInstanceState")
        super.onCreate(savedInstanceState)

        binding = ActivityDinerOnboarding01Binding.inflate(layoutInflater)
        setContentView(binding.root)
    }
}
