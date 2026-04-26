package com.example.test.data.model

data class User(
    val name: String = "词语旅人",
    val learningDays: Int = 12,
    val totalQuestions: Int = 86,
    val correctRate: Int = 78,
    val favorites: Set<Int> = setOf(1, 3)
)