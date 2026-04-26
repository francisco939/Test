package com.example.test.data.model

import java.io.Serializable

data class WordBankItem(
    val word: String,
    val pinyin: String,
    val type: String,
    val meaning: String,
    val correctSentence: String,
    val wrongSentences: List<String>,
    val category: String,
    val level: Int
) : Serializable