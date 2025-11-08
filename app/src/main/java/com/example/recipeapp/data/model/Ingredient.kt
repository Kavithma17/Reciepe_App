data class Ingredient(
    // ===== UML/submission fields =====
    val ingredientId: String? = null,
    val name: String,
    val quantity: String,

    // ===== API Extension fields =====
    val image: String? = null,
    val consistency: String? = null,
    val original: String? = null,
    val amount: Double? = null,
    val unit: String? = null,
    val meta: List<String>? = null,
    val aisle: String? = null
    // ...other measures or fields as needed from the API
)
