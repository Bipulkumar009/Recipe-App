package com.example.recipeapp.data.repository

import com.example.recipeapp.data.remote.RecipeAPIService
import com.example.recipeapp.data.remote.dto.RecipeDto
import com.example.recipeapp.domain.repository.RecipeRepository

class RecipeRepositoryImpl(private val apiService: RecipeAPIService) : RecipeRepository {
    override suspend fun getAllRecipes(): List<RecipeDto> {
        return apiService.getAllRecipes().recipes
    }

    override suspend fun getRecipeByID(id: Int): RecipeDto {
        return apiService.getRecipeByID(id)
    }
}
