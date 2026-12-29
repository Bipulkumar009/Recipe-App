package com.example.recipeapp.domain.repository

import com.example.recipeapp.data.remote.dto.RecipeDto


//Repository acts as a middle man b/w app and datasource and decides from where to fetch data
//Data Manager
interface RecipeRepository {
    suspend fun getAllRecipes(): List<RecipeDto>

    suspend fun getRecipeByID(id: Int): RecipeDto
}