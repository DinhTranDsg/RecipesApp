package com.example.formulacook.Controller

import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.View
import android.view.inputmethod.EditorInfo
import android.widget.Button
import android.widget.EditText
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.RecyclerView
import com.example.formulacook.Adapter.SearchAdapter
import com.example.formulacook.Model.ModelRecipes
import com.example.formulacook.Model.Recipes
import com.example.formulacook.R

class SearchActivity : AppCompatActivity() {

    private lateinit var btnBackRcp: ImageButton
    private lateinit var edtSearchRcp: EditText
    private lateinit var btnClearText: ImageView
    private lateinit var layoutEmptyState: LinearLayout
    private lateinit var rvSearchResults: RecyclerView

    private lateinit var searchAdapter: SearchAdapter
    private val modelRecipes = ModelRecipes()
    private var listResults = mutableListOf<Recipes>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.search_recipes)


        btnBackRcp = findViewById(R.id.btnBackRcp)
        edtSearchRcp = findViewById(R.id.edtSearchRcp)
        btnClearText = findViewById(R.id.imageView4)
        layoutEmptyState = findViewById(R.id.layoutEmptyState)
        rvSearchResults = findViewById(R.id.rvSearchResults)

        // gán Adapter
        searchAdapter = SearchAdapter(listResults)
        rvSearchResults.adapter = searchAdapter

        //  nút return
        btnBackRcp.setOnClickListener {
            finish()
        }

        // nuts xoá
        btnClearText.setOnClickListener {
            edtSearchRcp.text.clear()
            showEmptyState(true)
        }

        // hiện tìm kiếm theo chữ
        edtSearchRcp.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                val keyword = s.toString().trim()
                if (keyword.isNotEmpty()) {
                    executeSearch(keyword)
                } else {
                    showEmptyState(true) // xóa hết chữ thì quay về màn hình trống
                }
            }
            override fun afterTextChanged(s: Editable?) {}
        })


        edtSearchRcp.setOnEditorActionListener { _, actionId, _ ->
            if (actionId == EditorInfo.IME_ACTION_SEARCH) {
                val keyword = edtSearchRcp.text.toString().trim()
                if (keyword.isNotEmpty()) executeSearch(keyword)
                true
            } else {
                false
            }
        }


        val btnPizza: Button = findViewById(R.id.btnPizza)
        val btnPasta: Button = findViewById(R.id.btnPasta)
        val btnSushi: Button = findViewById(R.id.btnShushi)
        val btnCake: Button = findViewById(R.id.btnCake)

        val suggestionClickListener = View.OnClickListener { view ->
            val clickedButton = view as Button
            val keyword = clickedButton.text.toString()
            edtSearchRcp.setText(keyword)
            edtSearchRcp.setSelection(keyword.length)
            executeSearch(keyword)
        }

        btnPizza.setOnClickListener(suggestionClickListener)
        btnPasta.setOnClickListener(suggestionClickListener)
        btnSushi.setOnClickListener(suggestionClickListener)
        btnCake.setOnClickListener(suggestionClickListener)
    }

    // gọi API
    private fun executeSearch(keyword: String) {
        modelRecipes.searchRecipes(keyword) { response ->
            runOnUiThread {
                if (response != null && response.recipes.isNotEmpty()) {
                    listResults.clear()
                    listResults.addAll(response.recipes)
                    searchAdapter.updateData(listResults)
                    showEmptyState(false) // hiện danh sách, ẩn empty state
                } else {
                    showEmptyState(true) // ẩn danh sách, hiện empty state nếu không thấy món
                }
            }
        }
    }

    // đóng mở  giao diện
    private fun showEmptyState(isEmpty: Boolean) {
        if (isEmpty) {
            layoutEmptyState.visibility = View.VISIBLE
            rvSearchResults.visibility = View.GONE
        } else {
            layoutEmptyState.visibility = View.GONE
            rvSearchResults.visibility = View.VISIBLE
        }
    }
}
