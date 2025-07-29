package com.example.firstproject

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.firstproject.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)

        enableEdgeToEdge()
        setContentView(binding.root)

        var change=true

        binding.btnChange.setOnClickListener{
            if( change){
                binding.imgChangeView.setImageResource(R.mipmap.ic_image2)
                change=false
            }else{
                binding.imgChangeView.setImageResource(R.drawable.imrich2)
                change=true
            }

        }

    }
}

