package com.example.anik24

import android.graphics.Color
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.anik24.databinding.ItemCategoryBinding

class CategoryAdapter(
    private val categories: List<String>,
    private val onCategoryClick: (String) -> Unit
) : RecyclerView.Adapter<CategoryAdapter.CategoryViewHolder>() {

    private var selectedPosition = 0

    inner class CategoryViewHolder(val binding: ItemCategoryBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CategoryViewHolder {
        val binding = ItemCategoryBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return CategoryViewHolder(binding)
    }

    override fun onBindViewHolder(holder: CategoryViewHolder, position: Int) {
        val category = categories[position]
        holder.binding.tvCategoryName.text = category.replaceFirstChar { it.uppercase() }

        // মডার্ন ডিজাইনের কালার লজিক
        if (selectedPosition == position) {
            holder.binding.categoryCard.setCardBackgroundColor(Color.parseColor("#FF4B4B"))
            holder.binding.categoryCard.strokeWidth = 0
            holder.binding.tvCategoryName.setTextColor(Color.WHITE)
        } else {
            holder.binding.categoryCard.setCardBackgroundColor(Color.WHITE)
            holder.binding.categoryCard.strokeWidth = 2 // বর্ডার দেখানোর জন্য
            holder.binding.tvCategoryName.setTextColor(Color.parseColor("#888888"))
        }

        holder.itemView.setOnClickListener {
            val oldPos = selectedPosition
            selectedPosition = holder.adapterPosition
            notifyItemChanged(oldPos)
            notifyItemChanged(selectedPosition)
            onCategoryClick(category)
        }
    }

    override fun getItemCount() = categories.size
}