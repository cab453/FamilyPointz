package com.cambarbosa.familypointz.model

data class FamilyMember(
    val id: String = "",
    val familyId: String = "",
    val name: String = "",
    val email: String = "",
    val role: String = "child", // "parent" or "child"
    val colorHex: String = "#FF6B6B",
    val totalPoints: Int = 0,
    val avatarUrl: String = "",
    val canApproveRewards: Boolean = false, // Only parents
    val canManageActions: Boolean = false // Only parents
)