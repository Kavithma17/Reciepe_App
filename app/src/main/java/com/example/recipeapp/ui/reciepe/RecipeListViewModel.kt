

import Recipe
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.compose.viewModel


import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class RecipeViewModel : ViewModel() {

    // You can store your API key securely later (e.g., in BuildConfig)
    private val repository = RecipeRepository("64eeefaa5caa49f998fbcc4f754ba13e")

    private val _recipes = MutableStateFlow<List<Recipe>>(emptyList())
    val recipes: StateFlow<List<Recipe>> = _recipes

    private val _loading = MutableStateFlow(false)
    val loading: StateFlow<Boolean> = _loading

    fun loadRecipes(number: Int = 10) {
        viewModelScope.launch {
            _loading.value = true
            try {
                _recipes.value = repository.getRandomRecipes(number)
            } catch (e: Exception) {
                e.printStackTrace()
            } finally {
                _loading.value = false
            }
        }
    }
    private val _selectedRecipe = MutableStateFlow<Recipe?>(null)
    val selectedRecipe: StateFlow<Recipe?> = _selectedRecipe

    fun selectRecipe(recipe: Recipe) {
        _selectedRecipe.value = recipe
    }
    fun showRecipeDetails(recipe: Recipe) {
        viewModelScope.launch {
            _loading.value = true
            try {
                // Fetch detailed recipe from repository if needed
                _selectedRecipe.value = repository.getRecipeById(recipeId)
            } catch (e: Exception) {
                e.printStackTrace()
            } finally {
                _loading.value = false
            }
        }
    }
}
