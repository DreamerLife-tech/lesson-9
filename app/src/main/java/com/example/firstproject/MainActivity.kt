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

        // create 20 products Product(title = "Parrot", price = 100)
        // create adapter and submit list of products
        val list0fProduct = listOf<Product>(
            Product("Parrot", 100),
            Product("Apple", 200),
            Product("Cherry", 300),
            Product("Banana", 250),
            Product("Orange", 400),
            Product("Dragon Fruit", 1000)
        )
        val adapter=ExampleRecyclerAdapter()
        binding.rcProduct.adapter=adapter
        adapter.submitList(list0fProduct)
    }
}