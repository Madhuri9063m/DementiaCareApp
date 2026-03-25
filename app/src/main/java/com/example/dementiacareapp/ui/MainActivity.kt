package com.example.dementiacareapp.ui

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.dementiacareapp.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnCallFamily.setOnClickListener {
            startActivity(Intent(this, CallFamilyActivity::class.java))
        }

        binding.btnReminders.setOnClickListener {
            startActivity(Intent(this, RemindersActivity::class.java))
        }

        binding.btnWhoAmI.setOnClickListener {
            startActivity(Intent(this, WhoAmIActivity::class.java))
        }
    }
}
