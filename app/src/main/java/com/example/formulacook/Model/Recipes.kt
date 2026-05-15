package com.example.formulacook.Model


data class RecipesResponse(
    val recipes: List<Recipes>
)

data class Recipes(
    val id: Int,
    val name: String,
    val image: String,
    val rating: Double,
    val time: Int,
    val calories: Int
)