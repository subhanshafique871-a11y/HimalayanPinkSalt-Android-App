# Himalayan Pink Salt – Android Application

## Project Overview
Himalayan Pink Salt is an Android application developed using Java and XML in Android Studio. It provides user authentication, dashboard navigation, profile management, and product management features.

## Technologies Used
- Java
- XML
- Android Studio
- Android ListView
- BaseAdapter
- ArrayList

## Newly Implemented Assignment 3 Features

### 1. Custom Adapter
A custom `ProductAdapter` extending Android's `BaseAdapter` displays product information in a ListView.

### 2. Data Source
An internal Java `ArrayList<Product>` in `ProductData.java` stores product information, including product ID, name, description, price, and quantity. It supports adding, viewing, updating, and deleting products.

**Note:** Product data is currently stored in runtime memory and is not permanently saved after the app restarts.

### 3. Product Management
- Add new products.
- View product details.
- Edit existing products.
- Delete products with confirmation.

### 4. Menus
- Options Menu for general application actions.
- Context Menu for product-specific actions using long press.
- Popup Menu for product actions using the menu button.

### 5. Navigation
- Tab Navigation for Dashboard, Products, and Orders.
- Navigation Drawer for accessing application sections.
- Back buttons for returning to previous screens.

## Application Navigation Flow

1. Splash Screen
2. Login / Registration
3. Dashboard
4. Products
5. Add, View, Edit, or Delete Products
6. Profile and Logout

## Project Structure
- `DashboardActivity.java`
- `ProductsActivity.java`
- `ProductAdapter.java`
- `ProductData.java`
- `Product.java`
- `ProfileActivity.java`
- `activity_dashboard.xml`
- `activity_products.xml`
- `item_product.xml`

## Developer
Developed as an Android application academic assignment.
