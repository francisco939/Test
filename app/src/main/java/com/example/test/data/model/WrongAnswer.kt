package com.example.test.data.model

data class WrongAnswer(
    val id: Int = 0,
    val wordId: Int,
    val word: String,
    val pinyin: String,
    val userAnswer: Int,
    val correctAnswer: Int,
    val questionContent: String,
    val answeredTime: Long = System.currentTimeMillis()
)