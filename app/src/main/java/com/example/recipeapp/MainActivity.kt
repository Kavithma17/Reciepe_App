package com.example.recipeapp

import RecipeViewModel
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.*
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel

import com.example.recipeapp.ui.recipes.RecipeListScreen

import com.example.recipeapp.ui.theme.RecipeAppTheme


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            RecipeAppTheme {
                // Main app content
                Scaffold { innerPadding ->
                    RecipeListScreen(
                        modifier = Modifier.padding(innerPadding),
                        viewModel = viewModel<RecipeViewModel>()
                    )
                }
            }
        }
    }
}
