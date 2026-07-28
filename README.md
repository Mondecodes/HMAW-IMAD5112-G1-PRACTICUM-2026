# St10481150 Monde Magigaba

# Party Prep Tracker 🎊

**Party Prep Tracker** is an Android application made to help users organize and manage grocery lists for event planning. This project was developed as part of a technical requirement to show my understanding in Kotlin, parallel arrays, loops, and screen navigation.

## 🚀 Features

- **Splash Screen**: A Nice welcome screen with the app logo and title.
- **Main Dashboard**: 
    - Shows the total number of items to buy, calculated properly using loops.
    - Quick access to add new items or view the current list.
    - Festive **Purple & Gold** color scheme.
- **Add Item Screen**:
    - Input fields for Item Name, Category, Quantity, and Comments.
    - Input validation to ensure data accuracy.
- **Detailed View Screen**:
    - Shows a complete list of all the items.
    - Includes "Shopping Tips" for items with large quantities.
    - Easy navigation back to the main dashboard.

## 🛠️ Technical Implementation

- **Data Storage**: Utilizes **parallel arrays** (`ArrayList`) to manage item data (Names, Categories, Quantities, and Comments) efficiently.
- **Logic**: Implements **for-loops** to repeat through arrays for calculating totals and dynamically generating UI elements in the detailed view.
- **Navigation**: Clean transitions between activities using `Intent` and `finish()` for back-stack management.
- **UI/UX**: Custom XML layouts with a good theme and some Material Design components.

## 📂 Project Structure

- `DataManager.kt`: Centralized object for managing the parallel arrays and calculation logic.
- `MainActivity.kt`: The main place showing the item count summary.
- `AddItemActivity.kt`: Handles user input and data entry validation.
- `DetailedViewActivity.kt`: Dynamically shows the full shopping list.
- `SplashActivity.kt`: Manages the timed app entry.

## 📱 How to Run the app?
1. Open the project in **Android Studio**.
2. Connect an Android device or start an emulator (in my case, **BlueStacks**).
3. Click the **Run** button to install and launch the app.

---
Grocery App 2026 **Supplementary Exam** *Emeris Westville campus*