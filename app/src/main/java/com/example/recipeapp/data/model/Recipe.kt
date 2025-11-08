data class Recipe(
    val recipeId: String? = null,
    val title: String,
    val ingredients: List<String>,
    val steps: List<String>,
    val cuisineType: String,
    val dietaryType: String?,
    val preparationTime: Int,
    // === Additional API fields ===
    val imageUrl: String? = null,
    val summary: String? = null,
    val sourceUrl: String? = null,
    val servings: Int? = null,
    val readyInMinutes: Int? = null,
    val healthScore: Double? = null,
    val vegetarian: Boolean? = null,
    val vegan: Boolean? = null,
    val glutenFree: Boolean? = null,
    val dairyFree: Boolean? = null
    // etc.
)
