data class User(
    // ===== UML/submission fields =====
    val userId: String,
    val name: String,
    val email: String,
    val password: String,

    // ===== API Extension fields / App Enhancements =====
    val avatarUrl: String? = null,              // profile picture
    val preferences: List<String>? = null,      // dietary preferences, favorite cuisines
    val dateCreated: String? = null,            // for account registration date
    val isPremium: Boolean? = null,             // subscription, if used
    val lastLogin: String? = null,              // for analytics
    // ...add more as your app grows
)
