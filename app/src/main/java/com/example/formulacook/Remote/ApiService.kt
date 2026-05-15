package com.example.formulacook.Remote

import com.example.formulacook.Model.RecipesResponse
import com.example.formulacook.Model.Recipes
import retrofit2.Call
import retrofit2.http.GET

interface ApiService {
    @GET("recipes")
    fun getRecipes(): Call<RecipesResponse>

//    @GET("recipes")
//    fun getRecipes(): Call
}