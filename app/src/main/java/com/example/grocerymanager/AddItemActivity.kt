package com.example.grocerymanager

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class AddItemActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_add_item)

        val etName = findViewById<EditText>(R.id.etName)
        val etCategory = findViewById<EditText>(R.id.etCategory)
        val etQuantity = findViewById<EditText>(R.id.etQuantity)
        val etComments = findViewById<EditText>(R.id.etComments)
        val btnSave = findViewById<Button>(R.id.btnSave)
        val btnBack = findViewById<Button>(R.id.btnBackAdd)

        btnSave.setOnClickListener {
            val name = etName.text.toString()
            val category = etCategory.text.toString()
            val quantityStr = etQuantity.text.toString()
            val comments = etComments.text.toString()

            // Error Handling: Ensure input is valid
            if (name.isBlank() || category.isBlank() || quantityStr.isBlank()) {
                Toast.makeText(this, "Please fill in all required fields", Toast.LENGTH_SHORT).show()
            } else {
                val quantity = quantityStr.toIntOrNull()
                if (quantity == null) {
                    Toast.makeText(this, "Please enter a valid number for quantity", Toast.LENGTH_SHORT).show()
                } else {
                    // Add to parallel arrays via DataManager
                    DataManager.addItem(name, category, quantity, comments)
                    Toast.makeText(this, "Item added successfully!", Toast.LENGTH_SHORT).show()
                    finish() // Go back to main screen
                }
            }
        }

        btnBack.setOnClickListener {
            finish()
        }
    }
}
