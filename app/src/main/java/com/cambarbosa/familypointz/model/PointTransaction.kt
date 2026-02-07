package com.cambarbosa.familypointz.model

data class PointTransaction(
    val id: String = "",
    val familyId: String = "",
    val memberId: String = "", // Kid who earned/lost points
    val memberName: String = "",
    val actionId: String = "", // Reference to the Action
    val actionTitle: String = "",
    val points: Int = 0, // Can be positive or negative
    val type: String = "action", // "action", "reward_redemption", "manual_adjustment"
    val recordedBy: String = "", // memberId of who recorded it (parent or self)
    val recordedByName: String = "",
    val timestamp: Long = System.currentTimeMillis(),
    val notes: String = ""
)