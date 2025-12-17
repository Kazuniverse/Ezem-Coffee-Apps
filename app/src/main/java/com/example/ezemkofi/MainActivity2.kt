package com.example.ezemkofi

import android.animation.AnimatorSet
import android.animation.ObjectAnimator
import android.annotation.SuppressLint
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.ezemkofi.databinding.ActivityMain2Binding

class MainActivity2 : AppCompatActivity() {
    private lateinit var binding : ActivityMain2Binding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMain2Binding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.materialButton2.setOnClickListener {
            rotate(0.85f)
        }

        binding.materialButton.setOnClickListener {
            rotate(1f)
        }

        binding.materialButton3.setOnClickListener {
            rotate(1.15f)
        }
    }

    @SuppressLint("Recycle")
    private fun rotate(s1: Float) {
        val animator = AnimatorSet()

        val scaleY = ObjectAnimator.ofFloat(binding.imageView, "scaleY", s1)
        val scaleX = ObjectAnimator.ofFloat(binding.imageView, "scaleX", s1)
        val rotation = ObjectAnimator.ofFloat(binding.imageView, "rotation", 0f, 360f)

        animator.playTogether(scaleX, scaleY, rotation)
        animator.duration = 600
        animator.start()
    }
}