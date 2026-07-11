package com.example.anik24

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.anik24.databinding.ActivityCartBinding

class CartActivity : AppCompatActivity() {

    private lateinit var binding: ActivityCartBinding
    private lateinit var cartAdapter: CartAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityCartBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupRecyclerView()
        updateTotal()

        binding.btnProceedCheckout.setOnClickListener {
            if (CartManager.cartItems.isEmpty()) {
                Toast.makeText(this, "Your cart is empty!", Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(this, "Opening Payment Screen...", Toast.LENGTH_SHORT).show()
                // পরবর্তী ধাপে আমরা এখানে CheckoutActivity ওপেন করব
            }
        }
    }

    private fun setupRecyclerView() {
        cartAdapter = CartAdapter(CartManager.cartItems) { removedProduct ->
            CartManager.removeFromCart(removedProduct)
            cartAdapter.updateData(CartManager.cartItems)
            updateTotal()
        }
        binding.rvCartItems.layoutManager = LinearLayoutManager(this)
        binding.rvCartItems.adapter = cartAdapter
    }

    private fun updateTotal() {
        binding.tvTotalPrice.text = "$${String.format("%.2f", CartManager.getTotalPrice())}"
    }
}