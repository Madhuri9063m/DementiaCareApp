package com.example.dementiacareapp.ui

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.dementiacareapp.R
import com.example.dementiacareapp.databinding.ActivityWhoAmIBinding

class WhoAmIActivity : AppCompatActivity() {

    private lateinit var binding: ActivityWhoAmIBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityWhoAmIBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.userPhoto.setImageResource(android.R.drawable.ic_menu_call)
        binding.userName.text = getString(R.string.user_name)
        binding.userMessage.text = getString(R.string.user_message)
    }
}
