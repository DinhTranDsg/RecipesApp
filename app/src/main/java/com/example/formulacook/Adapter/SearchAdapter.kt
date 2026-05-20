package com.example.formulacook.Adapter

import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.formulacook.Controller.RecipeDetailActivity
import com.example.formulacook.Model.Recipes
import com.example.formulacook.R

class SearchAdapter(private var recipeList: List<Recipes>) :
    RecyclerView.Adapter<SearchAdapter.SearchViewHolder>() {

    class SearchViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val imgRecipe: ImageView = itemView.findViewById(R.id.imgRecipe)
        val tvRecipeName: TextView = itemView.findViewById(R.id.tvRecipeName)
        val tvRating: TextView = itemView.findViewById(R.id.tvRating)
        val tvCookingTime: TextView = itemView.findViewById(R.id.tvCookingTime)
        val tvCuisineAndCalories: TextView = itemView.findViewById(R.id.tvCuisineAndCalories)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): SearchViewHolder {
        // Sử dụng file item_recipes_search.xml mà bạn đã tạo
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_recipes_search, parent, false)
        return SearchViewHolder(view)
    }

    override fun onBindViewHolder(holder: SearchViewHolder, position: Int) {
        val recipe = recipeList[position]
        holder.tvRecipeName.text = recipe.name
        holder.tvRating.text = recipe.rating.toString()
        holder.tvCookingTime.text = "${recipe.time} min"
        holder.tvCuisineAndCalories.text = "Calories: ${recipe.cal} cal"

        Glide.with(holder.itemView.context)
            .load(recipe.image)
            .centerCrop()
            .into(holder.imgRecipe)


        holder.itemView.setOnClickListener {
            val context = holder.itemView.context
            val intent = Intent(context, RecipeDetailActivity::class.java)
            intent.putExtra("RECIPE_ID", recipe.id)
            context.startActivity(intent)
        }
    }

    override fun getItemCount(): Int = recipeList.size

    //cập nhật lại danh sách khi tìm kiếm từ khóa mới
    fun updateData(newList: List<Recipes>) {
        this.recipeList = newList
        notifyDataSetChanged()
    }
}