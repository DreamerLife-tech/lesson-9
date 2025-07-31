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

        val douSound = MediaPlayer.create(this, R.raw.dou)
        binding.btnDou.setOnClickListener {
            douSound.start()
        }


        val reSound = MediaPlayer.create(this, R.raw.re)
        binding.btnRe.setOnClickListener {
            reSound.start()
        }


        val miSound = MediaPlayer.create(this, R.raw.mi)
        binding.btnMi.setOnClickListener {
            miSound.start()
        }


        val faSound = MediaPlayer.create(this, R.raw.fa)
        binding.btnFa.setOnClickListener {
            faSound.start()
        }


        val solSound = MediaPlayer.create(this, R.raw.sol)
        binding.btnSol.setOnClickListener {
            solSound.start()
        }


        val laSound = MediaPlayer.create(this, R.raw.la)
        binding.btnLa.setOnClickListener {
            laSound.start()
        }


        val siSound = MediaPlayer.create(this, R.raw.si)
        binding.btnSi.setOnClickListener {
            siSound.start()
        }



    }
}