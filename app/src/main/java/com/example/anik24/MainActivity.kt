package com.example.anik24

import android.content.Intent
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.anik24.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private val viewModel: ProductViewModel by viewModels()
    private lateinit var productAdapter: ProductAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // প্রোডাক্ট অ্যাডাপ্টার এবং কার্টে অ্যাড করার লজিক
        productAdapter = ProductAdapter(emptyList()) { selectedProduct ->
            CartManager.addToCart(selectedProduct)

            // মডার্ন ডিজাইনের ব্যাজ (Badge) আপডেট
            binding.tvCartBadge.text = "${CartManager.cartItems.size}"
            Toast.makeText(this, "Added to cart!", Toast.LENGTH_SHORT).show()
        }

        binding.rvProducts.layoutManager = GridLayoutManager(this, 2)
        binding.rvProducts.adapter = productAdapter

        viewModel.products.observe(this) { updatedProducts ->
            productAdapter.updateList(updatedProducts)
        }

        viewModel.categories.observe(this) { categoriesList ->
            binding.rvCategories.layoutManager = LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false)
            binding.rvCategories.adapter = CategoryAdapter(categoriesList) { selectedCategory ->
                viewModel.filterByCategory(selectedCategory)
            }
        }

        // Cart আইকনে ক্লিক করলে CartActivity ওপেন হবে
        binding.cartLayout.setOnClickListener {
            val intent = Intent(this, CartActivity::class.java)
            startActivity(intent)
        }

        binding.searchView.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                viewModel.setSearchQuery(s.toString())
            }
            override fun afterTextChanged(s: Editable?) {}
        })
    }

    // কার্ট স্ক্রিন থেকে মেইন স্ক্রিনে ফিরে আসলে কার্টের সংখ্যা রিলোড হবে
    override fun onResume() {
        super.onResume()
        binding.tvCartBadge.text = "${CartManager.cartItems.size}"
    }
}