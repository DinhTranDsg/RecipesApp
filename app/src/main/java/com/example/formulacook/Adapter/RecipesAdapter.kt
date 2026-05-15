package com.example.formulacook.Adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.formulacook.Model.Recipes
import com.example.formulacook.R

class RecipesAdapter(private val recipeList: List<Recipes>) :
    RecyclerView.Adapter<RecipesAdapter.RecipeViewHolder>() {
    class RecipeViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val imgRecipe: ImageView = itemView.findViewById(R.id.imgRecipe)
        val txtName: TextView = itemView.findViewById(R.id.txtName)
        val txtInfo: TextView = itemView.findViewById(R.id.txtInfo)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecipeViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_main, parent, false)
        return RecipeViewHolder(view)
    }

    override fun onBindViewHolder(holder: RecipeViewHolder, position: Int) {
        val recipe = recipeList[position]
        // Gán
        holder.txtName.text = recipe.name
        holder.txtInfo.text = "⭐ ${recipe.rating} • ${recipe.time} min"
        // holder.itemView.context lấy từ item
        Glide.with(holder.itemView.context)
            // recipe.image lấy từ model
            .load(recipe.image)
            .centerCrop()
            .into(holder.imgRecipe)
    }
    override fun getItemCount(): Int {
        return recipeList.size
    }
}