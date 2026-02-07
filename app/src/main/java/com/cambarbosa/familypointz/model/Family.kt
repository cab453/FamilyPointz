package com.cambarbosa.familypointz.model

data class Family(
    val id: String = "",
    val name: String = "",
    val code: String = "",
    val createdBy: String = "", // userId of parent who created it
    val createdAt: Long = System.currentTimeMillis()
)