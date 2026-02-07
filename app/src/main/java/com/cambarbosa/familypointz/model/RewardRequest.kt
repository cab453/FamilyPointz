package com.cambarbosa.familypointz.model

data class RewardRequest(
    val id: String = "",
    val familyId: String = "",
    val rewardId: String = "",
    val rewardTitle: String = "",
    val rewardCost: Int = 0,
    val requestedBy: String = "", // memberId (kid)
    val requestedByName: String = "",
    val status: String = "pending", // "pending", "approved", "denied"
    val requestedAt: Long = System.currentTimeMillis(),
    val reviewedBy: String = "", // memberId (parent)
    val reviewedAt: Long? = null,
    val notes: String = "" // Optional notes from parent or kid
)