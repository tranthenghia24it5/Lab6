package com.example.lab6

import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.lab6.R

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val btnOne = findViewById<Button>(R.id.btnOne)
        val btnSix = findViewById<Button>(R.id.btnSix)
        val btnTwelve = findViewById<Button>(R.id.btnTwelve)

        btnOne.setOnClickListener {
            Toast.makeText(this, "You ordered 1 cupcake", Toast.LENGTH_SHORT).show()
        }

        btnSix.setOnClickListener {
            Toast.makeText(this, "You ordered 6 cupcakes", Toast.LENGTH_SHORT).show()
        }

        btnTwelve.setOnClickListener {
            Toast.makeText(this, "You ordered 12 cupcakes", Toast.LENGTH_SHORT).show()
        }
    }
}