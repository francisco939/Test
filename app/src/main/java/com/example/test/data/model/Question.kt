package com.example.test.data.model

data class Question(
    val wordId: Int,
    val word: String,
    val pinyin: String,
    val options: List<String>,
    val correct: Int, // 正确选项索引
    val explanation: String
)

data class UserAnswer(
    val questionIndex: Int,
    val selectedOption: Int,
    val isCorrect: Boolean
)

data class WrongQuestion(
    val question: Question,
    val userChoice: Int
)