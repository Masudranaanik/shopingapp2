package com.example.anik24

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch

class ProductViewModel : ViewModel() {

    private val _products = MutableLiveData<List<Product>>()
    val products: LiveData<List<Product>> get() = _products

    private val _categories = MutableLiveData<List<String>>()
    val categories: LiveData<List<String>> get() = _categories

    private val _cartCount = MutableLiveData<Int>(0)
    val cartCount: LiveData<Int> get() = _cartCount

    private var allProductsList = listOf<Product>()
    private var selectedCategory = "All"
    private var currentSearchQuery = ""

    init {
        fetchProducts()
    }

    private fun fetchProducts() {
        viewModelScope.launch {
            try {
                val response = RetrofitInstance.api.getAllProducts()
                if (response.isSuccessful && response.body() != null) {
                    allProductsList = response.body()!!
                    _products.postValue(allProductsList)

                    val dynamicCategories = mutableListOf("All")
                    dynamicCategories.addAll(allProductsList.map { it.category }.distinct())
                    _categories.postValue(dynamicCategories)
                }
            } catch (e: Exception) {
                // Error handling
            }
        }
    }

    fun filterByCategory(category: String) {
        selectedCategory = category
        applyFilter()
    }

    fun setSearchQuery(query: String) {
        currentSearchQuery = query
        applyFilter()
    }

    private fun applyFilter() {
        var filtered = allProductsList

        if (selectedCategory != "All") {
            filtered = filtered.filter { it.category == selectedCategory }
        }

        if (currentSearchQuery.isNotEmpty()) {
            filtered = filtered.filter { it.title.contains(currentSearchQuery, ignoreCase = true) }
        }

        _products.postValue(filtered)
    }

    fun addToCart() {
        _cartCount.value = (_cartCount.value ?: 0) + 1
    }
}