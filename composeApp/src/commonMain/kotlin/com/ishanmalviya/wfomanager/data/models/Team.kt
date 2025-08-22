package com.ishanmalviya.wfomanager.data.models

import kotlinx.serialization.Serializable

@Serializable
data class Team(
    val id: String = "",
    val name: String = "",
    val members: List<String> = emptyList(), // List of user IDs
    val createdAt: Long = 0L,
    val createdBy: String = "" // User ID of team creator
)
