package com.example.stageview.data.model

data class Venue(
    val id: String = "",
    val name: String = "",
    val city: String = "",
    val sections: List<String> = emptyList()
)