package com.example.grocerymanager

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var tvTotalItems: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        tvTotalItems = findViewById(R.id.tvTotalItems)
        val btnAddItem = findViewById<Button>(R.id.btnAddItem)
        val btnViewList = findViewById<Button>(R.id.btnViewList)

        updateTotal()

        btnAddItem.setOnClickListener {
            val intent = Intent(this, AddItemActivity::class.java)
            startActivity(intent)
        }

        btnViewList.setOnClickListener {
            val intent = Intent(this, DetailedViewActivity::class.java)
            startActivity(intent)
        }
    }

    override fun onResume() {
        super.onResume()
        updateTotal()
    }

    private fun updateTotal() {
        val total = DataManager.getTotalQuantity()
        tvTotalItems.text = "Total Items to Buy: $total"
    }
}
