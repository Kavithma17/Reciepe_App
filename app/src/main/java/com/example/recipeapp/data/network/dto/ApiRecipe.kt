package com.example.recipeapp.data.network.dto

data class ApiRecipe(
    val id: Int,
    val title: String,
    val image: String?,
    val readyInMinutes: Int,
    val servings: Int,
    val instructions: String?,
    val cuisines: List<String> = emptyList(),
    val vegetarian: Boolean? = null,
    val vegan: Boolean? = null,
    val glutenFree: Boolean? = null,
    val dairyFree: Boolean? = null,
    val extendedIngredients: List<ApiIngredient>
)
