package com.example.ezemkofi

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.lifecycleScope
import com.example.ezemkofi.databinding.ActivityMain3Binding
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import org.json.JSONObject
import java.net.HttpURLConnection
import java.net.URL

class MainActivity3 : AppCompatActivity() {
    private lateinit var bind : ActivityMain3Binding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        bind = ActivityMain3Binding.inflate(layoutInflater)
        setContentView(bind.root)

        val shared = getSharedPreferences("token", MODE_PRIVATE)
        val editor = shared.edit()


        if (shared.getString("token", "") != null) {
            startActivity(Intent(this, MainActivity::class.java))
        }

        bind.btnSubmit.setOnClickListener {
            lifecycleScope.launch (Dispatchers.IO) {
                val url = "http://192.168.100.161:5000/api/auth"
                val conn = URL(url).openConnection() as HttpURLConnection
                conn.requestMethod = "POST"
                conn.setRequestProperty("Content-Type", "application/json")

                val user = JSONObject().apply {
                    put("username", bind.name.text.toString())
                    put("password", bind.pass.text.toString())
                }

                val os = conn.outputStream
                os.write(user.toString().toByteArray())
                os.flush()
                os.close()

                val res = conn.responseCode
                if (res == HttpURLConnection.HTTP_OK)
                {
                    val ins = conn.inputStream.bufferedReader().readText()

                    startActivity(Intent(this@MainActivity3, MainActivity::class.java))
                    finish()

                    editor.putString("token", ins)
                    editor.apply()
                }
                else
                {
                    runOnUiThread {
                        Toast.makeText(this@MainActivity3, "Invalid Data", Toast.LENGTH_SHORT).show()
                    }
                }
            }
        }

    }
}