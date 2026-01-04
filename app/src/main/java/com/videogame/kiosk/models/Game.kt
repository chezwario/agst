package com.videogame.kiosk.models

data class Game(
    val id: Int,
    val name: String,
    val price: Double,
    val platform: String,
    val category: String,
    val subcategory: String,
    val imageResId: Int = 0 // ID de ressource d'image
)

data class CartItem(
    val game: Game,
    var quantity: Int
)

data class Category(
    val name: String,
    val subcategories: List<String>,
    val iconResId: Int = 0 // ID de ressource d'icône
)