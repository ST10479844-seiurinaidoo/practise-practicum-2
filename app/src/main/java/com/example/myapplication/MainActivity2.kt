package com.example.myapplication

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity2 : AppCompatActivity() {

    // Declare array lists at the class level
    private val items = arrayListOf<String>()
    private val categories = arrayListOf<String>()
    private val quantities = arrayListOf<Int>()
    private val comments = arrayListOf<String>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main2)

        // Handle window insets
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

        // Linking UI elements
        val itemInput = findViewById<EditText>(R.id.itemInput)
        val categoryInput = findViewById<EditText>(R.id.categoryInput)
        val quantityInput = findViewById<EditText>(R.id.quantityInput)
        val commentsInput = findViewById<EditText>(R.id.commentInput)

        val addButton = findViewById<Button>(R.id.addbutton)
        val displayButton = findViewById<Button>(R.id.Nextscreen)
        val exitButton = findViewById<Button>(R.id.exitbutton)

        // "Add" button click listener
        addButton.setOnClickListener {
            val item = itemInput.text.toString()
            val category = categoryInput.text.toString()
            val quantityText = quantityInput.text.toString()
            val comment = commentsInput.text.toString()

            // Validate input fields
            if (item.isBlank() || category.isBlank() || quantityText.isBlank() || comment.isBlank()) {
                Toast.makeText(this, "Please fill all required fields", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val quantity = quantityText.toIntOrNull()
            if (quantity == null || quantity <= 0) {
                Toast.makeText(this, "Rating must be a positive number!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // Add data to lists
            items.add(item)
            categories.add(category)
            quantities.add(quantity)
            comments.add(comment)

            Toast.makeText(this, "Recipe added successfully!", Toast.LENGTH_SHORT).show()

            // Clear input fields
            itemInput.text.clear()
            categoryInput.text.clear()
            quantityInput.text.clear()
            commentsInput.text.clear()
        }

        // "Display" button click listener
        displayButton.setOnClickListener {
            val intent = Intent(this, MainActivity3::class.java)
            intent.putStringArrayListExtra("items", items)
            intent.putStringArrayListExtra("categories", categories)
            intent.putIntegerArrayListExtra("quantities", ArrayList(quantities))
            intent.putStringArrayListExtra("comments", comments)
            startActivity(intent)
        }

        // "Exit" button click listener
        exitButton.setOnClickListener {
            finishAffinity() // Close the app
        }
    }
}

