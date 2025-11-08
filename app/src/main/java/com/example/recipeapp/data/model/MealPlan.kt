data class MealPlan(
    // ===== UML/submission fields =====
    val planId: String? = null,
    val weekStartDate: String,      // Use String or Date depending on your app logic
    val recipes: List<Recipe>,

    // ===== API Extension fields / App Enhancements =====
    val userId: String? = null,             // link to the owner user
    val planName: String? = null,           // optional title for a plan
    val calorieGoal: Int? = null,           // total calories for a week/plan
    val notes: String? = null,              // user notes or comments
    val createdAt: String? = null,          // creation timestamp
    val updatedAt: String? = null,          // last edit
    // ...add more as you expand app features
)
