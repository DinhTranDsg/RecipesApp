package com.example.formulacook.Controller

import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.formulacook.Adapter.RecipesAdapter
import com.example.formulacook.Model.ModelRecipes
import com.example.formulacook.Model.Recipes
import com.example.formulacook.R

class MainActivity : AppCompatActivity() {
    private lateinit var rcvMain: RecyclerView
    private lateinit var recipesAdapter: RecipesAdapter
    private val modelRecipes = ModelRecipes()
    private var listRecipes = mutableListOf<Recipes>()
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        rcvMain = findViewById(R.id.rcvMain)
        //  tạo 2 cột
        rcvMain.layoutManager = GridLayoutManager(this, 2)
        modelRecipes.fetchRecipes { response ->
            runOnUiThread {
                if (response != null) {
                    listRecipes.clear()
                    listRecipes.addAll(response.recipes)
                    // tạo adapter để gán rcv
                    recipesAdapter = RecipesAdapter(listRecipes)
                    rcvMain.adapter = recipesAdapter
                } else {
                    Toast.makeText(this, "Không tải được dữ liệu", Toast.LENGTH_LONG).show()
                }
            }
        }
    }
}