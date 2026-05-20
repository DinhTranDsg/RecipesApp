package com.example.formulacook.Model

import com.example.formulacook.Remote.RetrofitClient
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response
class ModelRecipes {
    fun fetchRecipes(callback: (RecipesResponse?) -> Unit) {
        RetrofitClient.apiService.getRecipes().enqueue(object : Callback<RecipesResponse> {
            override fun onResponse(
                call: Call<RecipesResponse>,
                response: Response<RecipesResponse>
            ) {
                if (response.isSuccessful) {
                    callback(response.body())
                } else {
                    callback(null)
                }
            }
            override fun onFailure(call: Call<RecipesResponse>, t: Throwable) {
                callback(null)

            }

        })
    }
    fun searchRecipes(keyword: String, callback: (RecipesResponse?) -> Unit) {
        RetrofitClient.apiService.searchRecipes(keyword).enqueue(object : Callback<RecipesResponse> {
            override fun onResponse(call: Call<RecipesResponse>, response: Response<RecipesResponse>) {
                if (response.isSuccessful) {
                    callback(response.body())
                } else {
                    callback(null)
                }
            }
            override fun onFailure(call: Call<RecipesResponse>, t: Throwable) {
                callback(null)
            }
        })
    }
    fun fetchRecipeDetail(id: Int, callback: (Recipes?) -> Unit) {

        RetrofitClient.apiService.getRecipeDetail(id).enqueue(object : Callback<Recipes> {
            override fun onResponse(call: Call<Recipes>, response: Response<Recipes>) {
                if (response.isSuccessful) {
                    callback(response.body())
                } else {
                    callback(null)
                }
            }

            override fun onFailure(call: Call<Recipes>, t: Throwable) {
                callback(null)
            }
        })
    }
}