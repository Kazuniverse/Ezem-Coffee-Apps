package com.example.ezemkofi

import android.R
import android.content.Intent
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.os.Bundle
import android.view.MenuItem
import android.view.ViewGroup
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.ezemkofi.databinding.ActivityMainBinding
import com.example.ezemkofi.databinding.CardCoffeeBinding
import com.google.android.material.chip.Chip
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import org.json.JSONArray
import org.json.JSONObject
import java.net.HttpURLConnection
import java.net.URL

class MainActivity : AppCompatActivity() {
    private lateinit var binding : ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val shared = getSharedPreferences("token", MODE_PRIVATE)

        lifecycleScope.launch(Dispatchers.IO) {
            val urlCat = "http://192.168.100.161:5000/api/coffee-category"
            val urlMe = "http://192.168.100.161:5000/api/me"
            val connCat = URL(urlCat).openConnection() as HttpURLConnection
            val connMe = URL(urlMe).openConnection() as HttpURLConnection
            connMe.requestMethod = "GET"
            connCat.requestMethod = "GET"
            val resCat = connCat.responseCode
            val resMe = connMe.responseCode
            connMe.setRequestProperty("Authorization", "Bearer ${shared.getString("token", "")}")

            if (resCat == HttpURLConnection.HTTP_OK && resMe == HttpURLConnection.HTTP_OK) {
                val insCat = connCat.inputStream.bufferedReader().readText()
                val categories = JSONArray(insCat)
                val me = JSONObject(connMe.getInputStream().bufferedReader().readText())

                runOnUiThread {
                    binding.cgCat.removeAllViews()

                    binding.name.text = me.getString("fullName")

                    for (i in 0 until categories.length()) {
                        val category = categories.getJSONObject(i)

                        val chip = Chip(this@MainActivity).apply {
                            text = category.getString("name")
                            id = category.getInt("id")
                            isCheckable = true
                            isClickable = true
                            R.style.TextAppearance_DeviceDefault_Widget_Button
                        }

                        chip.setOnClickListener {
                            if (!chip.isChecked)
                            {
                                getCoffee()
                            }
                            else
                            {
                                val categoryId = chip.id
                                getCoffee(categoryId)
                            }
                        }

                        binding.cgCat.addView(chip)
                    }
                }
            }
        }
        binding.ivSett.setOnClickListener {
            startActivity(Intent(this, MainActivity2::class.java))
        }


        getCoffee()
    }

    private fun getCoffee(categoryId: Int = 0) {
        lifecycleScope.launch (Dispatchers.IO) {
            val url = if (categoryId == 0) {
                "http://192.168.100.161:5000/api/coffee"
            } else {
                "http://192.168.100.161:5000/api/coffee?coffeeCategoryID=${categoryId}"
            }

            val conn = URL(url).openConnection() as HttpURLConnection
            conn.requestMethod = "GET"

            val res = conn.responseCode

            if (res == HttpURLConnection.HTTP_OK)
            {
                val ins = conn.inputStream.bufferedReader().readText()
                val coffees = JSONArray(ins)

                runOnUiThread {
                    binding.rvCardCoffee.adapter = object : RecyclerView.Adapter<MainActivity.CoffeeViewHolder>() {
                        override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MainActivity.CoffeeViewHolder {
                            return CoffeeViewHolder(CardCoffeeBinding.inflate(layoutInflater, parent, false))
                        }

                        override fun onBindViewHolder(holder: MainActivity.CoffeeViewHolder, position: Int) {
                            coffees.getJSONObject(position).let { coffee ->
                                holder.bind.title.text = coffee.getString("name")
                                holder.bind.rating.text = coffee.getString("rating")
                                holder.bind.price.text = "$${coffee.getString("price")}"

                                lifecycleScope.launch (Dispatchers.IO) {
                                    val urlImg = "http://192.168.100.161:5000/images/${coffee.getString("imagePath")}"
                                    val img = URL(urlImg).openStream()
                                    val bitmap = BitmapFactory.decodeStream(img)

                                    runOnUiThread {
                                        holder.bind.image.setImageBitmap(bitmap)
                                    }
                                }
                            }
                        }

                        override fun getItemCount(): Int {
                            return coffees.length()
                        }
                    }
                    binding.rvCardCoffee.layoutManager = LinearLayoutManager(this@MainActivity, LinearLayoutManager.HORIZONTAL, false)
                }
            }
        }
    }

    class CoffeeViewHolder(val bind: CardCoffeeBinding) : RecyclerView.ViewHolder(bind.root)
}