package com.example.test.data.model

data class FavoriteWord(
    val wordId: Int,
    val word: String,
    val pinyin: String,
    val addedTime: Long = System.currentTimeMillis()
)