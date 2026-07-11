package com.example.anik24

object CartManager {
    val cartItems = mutableListOf<Product>()

    fun addToCart(product: Product) {
        cartItems.add(product)
    }

    fun removeFromCart(product: Product) {
        cartItems.remove(product)
    }

    fun getTotalPrice(): Double {
        return cartItems.sumOf { it.price }
    }
}