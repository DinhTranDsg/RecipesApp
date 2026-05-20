package com.example.formulacook.Model

import com.google.gson.annotations.SerializedName


data class RecipesResponse(
    val recipes: List<Recipes>
)

data class Recipes(
    val id: Int,
    val name: String,
    val ingredients: List<String>,
    val instructions: List<String>,

    @SerializedName("prepTimeMinutes")
    val time: Int,

    @SerializedName("cookTimeMinutes")
    val cook: Int,

    @SerializedName("servings")
    val serve: Int,

    val difficulty: String,
    val cuisine: String,


    @SerializedName("caloriesPerServing")
    val cal: Int,

    val tags: List<String>,
    val image: String,
    val rating: Double,

    @SerializedName("reviewCount")
    val count: Int,

    @SerializedName("mealType")
    val type: List<String>
)
