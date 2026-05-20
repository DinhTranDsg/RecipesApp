package com.example.formulacook.Controller

import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.formulacook.Model.ModelRecipes
import com.example.formulacook.R

class RecipeDetailActivity : AppCompatActivity() {

    private lateinit var imgDetail: ImageView
    private lateinit var toolbarDetail: Toolbar
    private lateinit var tvDetailName: TextView
    private lateinit var tvDetailRating: TextView
    private lateinit var tvDetailSubInfo: TextView
    private lateinit var tvDetailTime: TextView
    private lateinit var tvDetailCalories: TextView
    private lateinit var tvDetailServings: TextView
    private lateinit var tvDetailIngredients: TextView
    private lateinit var tvDetailInstructions: TextView
    private lateinit var rvDetailTags: RecyclerView

    private val modelRecipes = ModelRecipes()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_recipe_detail)

        imgDetail = findViewById(R.id.imgDetail)
        toolbarDetail = findViewById(R.id.toolbarDetail)
        tvDetailName = findViewById(R.id.tvDetailName)
        tvDetailRating = findViewById(R.id.tvDetailRating)
        tvDetailSubInfo = findViewById(R.id.tvDetailSubInfo)
        tvDetailTime = findViewById(R.id.tvDetailTime)
        tvDetailCalories = findViewById(R.id.tvDetailCalories)
        tvDetailServings = findViewById(R.id.tvDetailServings)
        tvDetailIngredients = findViewById(R.id.tvDetailIngredients)
        tvDetailInstructions = findViewById(R.id.tvDetailInstructions)
        rvDetailTags = findViewById(R.id.rvDetailTags)

//  nút back
        setSupportActionBar(toolbarDetail)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        toolbarDetail.setNavigationOnClickListener {
            finish()
        }


        val recipeId = intent.getIntExtra("RECIPE_ID", -1)

        if (recipeId != -1) {
            modelRecipes.fetchRecipeDetail(recipeId) { recipe ->
                runOnUiThread {
                    if (recipe != null) {
                        // đổ dữ liệu lên giao diện
                        tvDetailName.text = recipe.name

                        tvDetailRating.text = "${recipe.rating} (${recipe.count} reviews)"

                        tvDetailSubInfo.text = "${recipe.cuisine} • ${recipe.difficulty} • ${recipe.type.joinToString(", ")}"

                        val totalTime = recipe.time + recipe.cook
                        tvDetailTime.text = "🕒 $totalTime min"
                        tvDetailCalories.text = "🔥 ${recipe.cal} cal"
                        tvDetailServings.text = "👥 ${recipe.serve} servings"
                        tvDetailIngredients.text = recipe.ingredients.joinToString("\n") { "• $it" }
                        tvDetailInstructions.text = recipe.instructions.mapIndexed { index, step ->
                            "${index + 1}. $step"
                        }.joinToString("\n")

                        // Load  bằng Glide
                        Glide.with(imgDetail.context)
                            .load(recipe.image)
                            .into(imgDetail)

                    } else {
                        Toast.makeText(this@RecipeDetailActivity, "Lỗi tải chi tiết món ăn", Toast.LENGTH_SHORT).show()
                    }
                }
            }
        }
    }
}