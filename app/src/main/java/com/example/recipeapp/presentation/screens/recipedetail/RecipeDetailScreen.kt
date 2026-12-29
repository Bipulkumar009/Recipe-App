package com.example.recipeapp.presentation.screens.recipedetail

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.ChevronLeft
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.recipeapp.presentation.components.ErrorMessage
import com.example.recipeapp.presentation.components.LoadingIndicator
import com.example.recipeapp.presentation.components.MyTopBar
import com.example.recipeapp.presentation.viewmodels.RecipeDetailViewModel
import com.example.recipeapp.ui.theme.appOrange


@Composable
fun RecipeDetailScreen(
    recipeId: Int,
    onBack: () -> Unit,
    viewModel: RecipeDetailViewModel = viewModel()
) {
    LaunchedEffect(recipeId) {
        viewModel.fetchRecipeDetail(recipeId)
    }

    Scaffold(
        topBar = {
            MyTopBar(
                title = "Recipe Detail",
                onBackClick = onBack,
                icon = Icons.AutoMirrored.Filled.ArrowBack
            )
        },
    ) { innerPadding ->

        Box(
            modifier = Modifier.fillMaxSize()
                .padding(innerPadding)
                .background(color = appOrange.copy(alpha = 0.02f))
        ) {
            when {
                viewModel.isLoading -> LoadingIndicator(strokeWidth = 1.dp)

                viewModel.errorMessage != null -> ErrorMessage(
                    errorMessage = viewModel.errorMessage,
                    onRetry = { viewModel.fetchRecipeDetail(recipeId) }
                )

                viewModel.recipe != null -> {
                    RecipeDetailContent(details = viewModel.recipe!!)   // !! is not null assertior
                }
            }
        }

    }
}