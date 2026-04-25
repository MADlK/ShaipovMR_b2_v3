package com.example.shaipovmr_02_03

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.EditText
import android.widget.Toast

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val share = getSharedPreferences("Share", MODE_PRIVATE)
        val editor = share.edit()
        val Login = findViewById<EditText>(R.id.Login)
        val Pass = findViewById<EditText>(R.id.Pass)
        val btn = findViewById<androidx.appcompat.widget.AppCompatButton>(R.id.regbtn)

        btn.setOnClickListener()
        {
            if(Login.text.toString().trim().isBlank()
                || Pass.text.toString().trim().isBlank() )
            {
                Toast.makeText(this, "Логин или пароль пустые", Toast.LENGTH_SHORT).show()


            }
            else
            {
                if(share.getString("Login", "-1") == "-1" || share.getString("Pass", "-1") == "-1")
                {
                    editor.putString("Login",Login.text.toString().trim())
                    editor.putString("Pass",Pass.text.toString().trim())
                    editor.apply()
                    val intent = Intent(this, CalcCostHouse::class.java)
                    startActivity(intent)
                }
                else if(share.getString("Login", "-1") == Login.text.toString().trim()
                    && share.getString("Pass", "-1") == Pass.text.toString().trim())
                {
                    val intent = Intent(this, CalcCostHouse::class.java)
                    startActivity(intent)
                }
                else{
                    Toast.makeText(this, "Логин или пароль не совпадают", Toast.LENGTH_SHORT).show()
                }
            }
        }
    }
}