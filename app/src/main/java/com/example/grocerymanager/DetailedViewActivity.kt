package com.example.grocerymanager

import android.os.Bundle
import android.view.Gravity
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat

class DetailedViewActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detailed_view)

        val containerItems = findViewById<LinearLayout>(R.id.containerItems)
        val btnBack = findViewById<Button>(R.id.btnBackView)

        displayItems(containerItems)

        btnBack.setOnClickListener {
            finish()
        }
    }

    private fun displayItems(container: LinearLayout) {
        container.removeAllViews()

        // Requirement: Use loops to iterate through parallel arrays
        for (i in 0 until DataManager.itemNames.size) {
            val name = DataManager.itemNames[i]
            val category = DataManager.itemCategories[i]
            val quantity = DataManager.itemQuantities[i]
            val comment = DataManager.itemComments[i]

            // Create a "card" for each item
            val itemLayout = LinearLayout(this)
            itemLayout.orientation = LinearLayout.VERTICAL
            itemLayout.setPadding(32, 32, 32, 32)
            val params = LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
            )
            params.setMargins(0, 0, 0, 24)
            itemLayout.layoutParams = params
            itemLayout.background = ContextCompat.getDrawable(this, android.R.drawable.editbox_background)
            itemLayout.elevation = 4f

            val tvName = TextView(this)
            tvName.text = "Item: $name"
            tvName.setTextSize(android.util.TypedValue.COMPLEX_UNIT_SP, 18f)
            tvName.setTypeface(null, android.graphics.Typeface.BOLD)
            tvName.setTextColor(ContextCompat.getColor(this, R.color.purple_primary))

            val tvCategory = TextView(this)
            tvCategory.text = "Category: $category"
            
            val tvQuantity = TextView(this)
            tvQuantity.text = "Quantity: $quantity"

            val tvComments = TextView(this)
            tvComments.text = "Notes: $comment"
            tvComments.setTypeface(null, android.graphics.Typeface.ITALIC)

            itemLayout.addView(tvName)
            itemLayout.addView(tvCategory)
            itemLayout.addView(tvQuantity)
            itemLayout.addView(tvComments)

            // Creative addition: Shopping Tip
            if (quantity > 20) {
                val tvTip = TextView(this)
                tvTip.text = "💡 Tip: Bulk buy recommended for this item!"
                tvTip.setTextColor(ContextCompat.getColor(this, android.R.color.holo_blue_dark))
                tvTip.setPadding(0, 8, 0, 0)
                itemLayout.addView(tvTip)
            }

            container.addView(itemLayout)
        }
    }
}
