package com.example.test.data.model

data class Word(
    val id: Int,
    val name: String,
    val pinyin: String,
    val definition: String,
    val pos: String, // 词性
    val synonyms: List<String>, // 近义词
    val antonyms: List<String>, // 反义词
    val examples: List<String> // 例句
)