package com.example.anik24

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.anik24.databinding.ItemCartBinding

class CartAdapter(
    private var cartList: List<Product>,
    private val onRemoveClick: (Product) -> Unit
) : RecyclerView.Adapter<CartAdapter.CartViewHolder>() {

    inner class CartViewHolder(val binding: ItemCartBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CartViewHolder {
        val binding = ItemCartBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return CartViewHolder(binding)
    }

    override fun onBindViewHolder(holder: CartViewHolder, position: Int) {
        val product = cartList[position]
        holder.binding.cartProductTitle.text = product.title
        holder.binding.cartProductPrice.text = "$${product.price}"

        Glide.with(holder.itemView.context).load(product.image).into(holder.binding.cartProductImage)

        holder.binding.btnRemoveItem.setOnClickListener {
            onRemoveClick(product)
        }
    }

    override fun getItemCount() = cartList.size

    fun updateData(newList: List<Product>) {
        cartList = newList
        notifyDataSetChanged()
    }
}