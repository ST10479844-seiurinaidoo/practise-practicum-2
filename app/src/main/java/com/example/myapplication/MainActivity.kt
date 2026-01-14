package com.example.myapplication

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        // Link buttons from XML
        val mainMenuButton: Button = findViewById(R.id.mainmenubutton)
        val exitButton: Button = findViewById(R.id.exitbutton)

        // Main Menu button click
        mainMenuButton.setOnClickListener {
            val intent = Intent(this, MainActivity2::class.java)
            startActivity(intent)
        }

        // Exit button click
        exitButton.setOnClickListener {
            finish() // Closes the app
        }
    }
}




