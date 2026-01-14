package com.example.myapplication

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity3 : AppCompatActivity() {

    // View variables
    private lateinit var allItemsText: EditText
    private lateinit var filteredText: EditText
    private lateinit var mainMenuButton: Button
    private lateinit var allItemsButton: Button
    private lateinit var filterButton: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main3)

        // Handle system bar padding
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(
                systemBars.left,
                systemBars.top,
                systemBars.right,
                systemBars.bottom
            )
            insets
        }

        // Link views
        allItemsText = findViewById(R.id.allItemsText)
        filteredText = findViewById(R.id.filterText)
        mainMenuButton = findViewById(R.id.mainMenuButton)
        allItemsButton = findViewById(R.id.allItems)
        filterButton = findViewById(R.id.filterButton)

        // Receive data from MainActivity2
        val items = intent.getStringArrayListExtra("items") ?: arrayListOf()
        val categories = intent.getStringArrayListExtra("categories") ?: arrayListOf()
        val quantities = intent.getIntegerArrayListExtra("quantities") ?: arrayListOf()
        val comments = intent.getStringArrayListExtra("comments") ?: arrayListOf()

        // Display all items
        allItemsButton.setOnClickListener {
            if (items.isEmpty()) {
                allItemsText.setText("No recipes added!")
            } else {
                val list = items.indices.joinToString("\n\n") {
                    "${items[it]} (${categories[it]})\nRating: ${quantities[it]}\nIngredients: ${comments[it]}"
                }
                allItemsText.setText(list)
            }
        }

        // Filter recipes with rating >= 2
        filterButton.setOnClickListener {
            val filtered = items.indices
                .filter { quantities[it] >= 2 }
                .joinToString("\n\n") {
                    "${items[it]} (Rating: ${quantities[it]})"
                }

            filteredText.setText(
                if (filtered.isBlank())
                    "No recipes with rating 2 or higher"
                else
                    filtered
            )
        }

        // Return to MainActivity2
        mainMenuButton.setOnClickListener {
            val intent = Intent(this, MainActivity2::class.java)
            startActivity(intent)
            finish()
        }
    }
}

