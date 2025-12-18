package com.example.ezemkofi

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContract
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.ezemkofi.databinding.ActivityDummyBinding

class DummyActivity : AppCompatActivity() {
    private lateinit var bind : ActivityDummyBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        bind = ActivityDummyBinding.inflate(layoutInflater)
        setContentView(bind.root)

        val launcher = registerForActivityResult(
            ActivityResultContracts.StartActivityForResult()
        ) { result ->
            if (result.resultCode == Activity.RESULT_OK) {
                val data = result.data
                bind.tvP.text = data?.getStringExtra("result")
                bind.tvD.text = data?.getStringExtra("")
            }
        }

        bind.btnP.setOnClickListener {
            val intent = Intent(this, DummyActivity2::class.java)
            launcher.launch(intent)
        }
    }
}