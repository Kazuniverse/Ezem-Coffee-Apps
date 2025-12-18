package com.example.ezemkofi

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.ezemkofi.databinding.ActivityDummy2Binding
import com.example.ezemkofi.databinding.ActivityDummyBinding
import com.google.android.material.datepicker.MaterialDatePicker
import java.text.SimpleDateFormat
import java.util.Date

class DummyActivity2 : AppCompatActivity() {
    private lateinit var bind : ActivityDummy2Binding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        bind = ActivityDummy2Binding.inflate(layoutInflater)
        setContentView(bind.root)

        bind.tv2.setOnClickListener {
            val dtp = MaterialDatePicker.Builder.datePicker()
            dtp.setTitleText("Tanggal Lahir")
            val builderDate = dtp.build()
            builderDate.addOnPositiveButtonClickListener { lng ->
                val date = Date(lng)
                val formatter = SimpleDateFormat("dd-MM-yyyy")
                bind.tv2.setText(formatter.format(date))
            }
            builderDate.show(supportFragmentManager, null)
        }

        val resultIntent = Intent()
        resultIntent.putExtra("date", bind.tv2.text.toString())
        resultIntent.putExtra("result", bind.tv1.text.toString())

        setResult(Activity.RESULT_OK, resultIntent)
        finish()
    }
}