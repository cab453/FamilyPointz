package com.cambarbosa.familypointz.model

data class Reward(
    val id: String = "",
    val familyId: String = "",
    val title: String = "", // "Ice cream trip", "Movie tickets"
    val description: String = "",
    val cost: Int = 0, // Points needed to redeem
    val isActive: Boolean = true, // Parents can disable
    val imageUrl: String = "",
    val createdAt: Long = System.currentTimeMillis()
)