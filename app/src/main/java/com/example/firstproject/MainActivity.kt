package com.example.firstproject

import android.media.MediaPlayer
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

        val fragment1=ExampleFirstFragment()
        binding.btnShowFragmentFirst.setOnClickListener {
            supportFragmentManager.beginTransaction().add(binding.tvPlaceForFragment.id, fragment1).commit()
        }

        val fragment2=ExampleSecondFragment()
        binding.btnShowFragmentSecond.setOnClickListener {
            supportFragmentManager.beginTransaction().replace(binding.tvPlaceForFragment.id, fragment2).commit()
        }
        binding.btnRemoveFragment.setOnClickListener {
            supportFragmentManager.beginTransaction().remove(fragment1).commit()
            supportFragmentManager.beginTransaction().remove(fragment2).commit()
        }


    }
}