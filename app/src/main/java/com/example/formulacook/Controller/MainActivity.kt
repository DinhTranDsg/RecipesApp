package com.example.formulacook.Controller

import android.content.Intent // THÊM DÒNG NÀY ĐỂ CHUYỂN MÀN HÌNH
import android.os.Bundle
import android.widget.EditText // THÊM DÒNG NÀY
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
    private lateinit var edtSearch: EditText

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        edtSearch = findViewById(R.id.edtSearch)
        edtSearch.setOnClickListener {
            // chuyển họ sang màn hình SearchActivity
            val intent = Intent(this, SearchActivity::class.java)
            startActivity(intent)
        }
        edtSearch.setOnFocusChangeListener { _, hasFocus ->
            if (hasFocus) {
                val intent = Intent(this, SearchActivity::class.java)
                startActivity(intent)
            }
        }

        rcvMain = findViewById(R.id.rcvMain)
        rcvMain.layoutManager = GridLayoutManager(this, 2)
        modelRecipes.fetchRecipes { response ->
            runOnUiThread {
                if (response != null) {
                    listRecipes.clear()
                    listRecipes.addAll(response.recipes)
                    recipesAdapter = RecipesAdapter(listRecipes)
                    rcvMain.adapter = recipesAdapter
                } else {
                    Toast.makeText(this, "Không tải được dữ liệu", Toast.LENGTH_LONG).show()
                }
            }
        }
    }
}