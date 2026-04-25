package com.example.shaipovmr_02_03

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.EditText
import android.widget.Spinner
import android.widget.Toast

class CalcCostHouse : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_calc_cost_house)

        val mass = arrayOf(
            "1-о комнатная квартира" ,
            "2. 2-х комнатная квартира" ,
            "3. 3-х комнатная квартира" ,
            "4. Студия"
        )

        val spinner = findViewById<Spinner>(R.id.spinner)
        val adapter = ArrayAdapter(this,android.R.layout.simple_spinner_item, mass)

        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)

        spinner.adapter = adapter

        val btn = findViewById<androidx.appcompat.widget.AppCompatButton>(R.id.gocalc)
        val metr = findViewById<EditText>(R.id.metr)

        btn.setOnClickListener()
        {
            if(metr.text.toString().isBlank())
            {
                Toast.makeText(this, "надо ввести количество метров",Toast.LENGTH_SHORT).show()
            }
            else{
                val share = getSharedPreferences("Share" , MODE_PRIVATE)
                val editor = share.edit()
                val met = metr.text.toString()
                val metint = met.toInt()
                editor.putInt("metr",metint)
                editor.apply()
                val intent = Intent(this, Calc::class.java)
                startActivity(intent)
            }
        }


    }
}