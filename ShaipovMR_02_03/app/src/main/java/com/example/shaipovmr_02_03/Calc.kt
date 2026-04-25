package com.example.shaipovmr_02_03

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView

class Calc : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_calc)


        val img = findViewById<ImageView>(R.id.backimg)
        img.setOnClickListener()
        {
            val intent = Intent(this, CalcCostHouse::class.java)
            startActivity(intent)
        }

        val gomain = findViewById<androidx.appcompat.widget.AppCompatButton>(R.id.gomain)
        gomain.setOnClickListener()
        {
            val intent = Intent(this, MainActivity::class.java)
            startActivity(intent)
        }
        val metres = findViewById<TextView>(R.id.metres)
        val share = getSharedPreferences("Share", MODE_PRIVATE)
        metres.text = share.getInt("metr", -1).toString()
    }
}