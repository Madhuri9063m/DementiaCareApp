package com.example.dementiacareapp.ui

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.dementiacareapp.R
import com.example.dementiacareapp.adapter.ContactAdapter
import com.example.dementiacareapp.data.Contact
import com.example.dementiacareapp.databinding.ActivityCallFamilyBinding

class CallFamilyActivity : AppCompatActivity() {

    private lateinit var binding: ActivityCallFamilyBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityCallFamilyBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val contacts = listOf(
            Contact(getString(R.string.contact_1_name), "+1234567890", android.R.drawable.ic_menu_call),
            Contact(getString(R.string.contact_2_name), "+1987654321", android.R.drawable.ic_menu_call),
            Contact(getString(R.string.contact_3_name), "+1122334455", android.R.drawable.ic_menu_call)
        )

        binding.rvContacts.layoutManager = LinearLayoutManager(this)
        binding.rvContacts.adapter = ContactAdapter(contacts) { contact ->
            val dialIntent = Intent(Intent.ACTION_DIAL).apply {
                data = Uri.parse("tel:${contact.phoneNumber}")
            }
            startActivity(dialIntent)
        }
    }
}
