package com.example.stageview.data.model

data class SeatPhoto(
    val id: String = "",
    val venueId: String = "",
    val section: String = "",        // 區域，例如 "A區"
    val row: String = "",            // 排數
    val imageUrl: String = "",
    val uploaderId: String = "",
    val eventName: String = "",
    val rating: Float = 0f,
    val timestamp: Long = 0L
)