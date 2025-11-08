import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import com.example.recipeapp.data.network.RequestManager
import Recipe

class RecipeRepository(private val apiKey: String) {

    suspend fun getRandomRecipes(number: Int): List<Recipe> = withContext(Dispatchers.IO) {
        try {
            val response = RequestManager.api.getRandomRecipes(number, apiKey)

            response.recipes.map { apiRecipe ->
                Recipe(
                    recipeId = apiRecipe.id.toString(),
                    title = apiRecipe.title,
                    ingredients = apiRecipe.extendedIngredients.map {
                        "${it.amount} ${it.unit} ${it.name}"
                    },
                    steps = apiRecipe.instructions
                        ?.split(".")
                        ?.filter { it.isNotBlank() }
                        ?: emptyList(),
                    cuisineType = apiRecipe.cuisines.firstOrNull() ?: "Unknown",
                    dietaryType = when {
                        apiRecipe.vegan == true -> "Vegan"
                        apiRecipe.vegetarian == true -> "Vegetarian"
                        else -> "None"
                    },
                    preparationTime = apiRecipe.readyInMinutes,
                    imageUrl = apiRecipe.image,

                )
            }
        } catch (e: Exception) {
            e.printStackTrace()
            emptyList()
        }
    }
}
