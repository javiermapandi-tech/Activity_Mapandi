package com.example.android_mapandi

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Button 1: Navigates to SecondActivity
        val superButton = findViewById<Button>(R.id.superButton)
        superButton.setOnClickListener {
            val intent = Intent(this, SecondActivity::class.java)
            startActivity(intent)
        }

        // Button 2: Displays Settings Toast
        val superButton2 = findViewById<Button>(R.id.superButton2)
        superButton2.setOnClickListener {
            Toast.makeText(this, "Settings clicked!", Toast.LENGTH_SHORT).show()
        }

        // Button 3: Displays About Toast
        val superButton3 = findViewById<Button>(R.id.superButton3)
        superButton3.setOnClickListener {
            Toast.makeText(this, "About clicked!", Toast.LENGTH_SHORT).show()
        }
    }
}