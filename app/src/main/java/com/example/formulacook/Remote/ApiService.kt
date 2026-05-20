package com.example.formulacook.Remote

import com.example.formulacook.Model.RecipesResponse
import com.example.formulacook.Model.Recipes
import retrofit2.Call
import retrofit2.http.GET
import retrofit2.http.Query
import retrofit2.http.Path
interface ApiService {
    @GET("recipes")
    fun getRecipes(): Call<RecipesResponse>
    @GET("recipes/search")
    fun searchRecipes(
        @Query("q") keyword: String
    ): Call<RecipesResponse>
    @GET("recipes/{id}")
    fun getRecipeDetail(@Path("id") id: Int): Call<Recipes>


}