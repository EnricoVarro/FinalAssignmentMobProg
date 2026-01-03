package com.example.finalassignment

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.finalassignment.databinding.ActivityDetailBinding

class DetailActivity : AppCompatActivity() {

    private lateinit var binding: ActivityDetailBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val title = intent.getStringExtra("title") ?: "-"
        val completed = intent.getBooleanExtra("completed", false)

        binding.tvName.text = "Enrico Navarro Lesmana"
        binding.tvNim.text = "2702227473"
        binding.tvTitle.text = title
        binding.tvStatus.text =
            if (completed) "Completed" else "Not Completed"
    }
}
