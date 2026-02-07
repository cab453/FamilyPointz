package com.cambarbosa.familypointz.model

data class Action(
    val id: String = "",
    val familyId: String = "",
    val title: String = "", // "Make your bed", "Score in basketball"
    val description: String = "",
    val points: Int = 0, // Positive for rewards, negative for penalties
    val category: String = "chore", // "chore", "sports", "behavior", "penalty"
    val isActive: Boolean = true, // Parents can disable without deleting
    val createdAt: Long = System.currentTimeMillis()
)