package com.example.examrev1.components


data class Matches(
    val id: Int,
    val team1: String,
    val team2: String,
    val imageteam1: Int,
    val imageteam2: Int,
    val date: String,
    val time: String,
    var isBookmarked: Boolean = false
)