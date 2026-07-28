package com.example.grocerymanager

object DataManager {
    val itemNames = ArrayList<String>()
    val itemCategories = ArrayList<String>()
    val itemQuantities = ArrayList<Int>()
    val itemComments = ArrayList<String>()

    init {
        // Sample data
        addItem("Paper cups", "Supplies", 50, "Red ones for the theme")
        addItem("Soda bottles", "Beverages", 10, "Mix of cola & orange")
        addItem("Potato Chips", "Snacks", 5, "Large bags only")
    }

    fun addItem(name: String, category: String, quantity: Int, comment: String) {
        itemNames.add(name)
        itemCategories.add(category)
        itemQuantities.add(quantity)
        itemComments.add(comment)
    }

    fun getTotalQuantity(): Int {
        var total = 0
        // Requirement: Use a loop to calculate the total number of items
        for (quantity in itemQuantities) {
            total += quantity
        }
        return total
    }
}
