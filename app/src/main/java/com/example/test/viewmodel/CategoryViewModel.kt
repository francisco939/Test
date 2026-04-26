package com.example.test.viewmodel

import androidx.lifecycle.ViewModel
import com.example.test.data.model.Word
import com.example.test.data.repository.WordRepository

class CategoryViewModel(private val repository: WordRepository) : ViewModel() {
    private var selectedCategory: String = "写人"

    fun getCategories(): List<String> = repository.getCategories()
    fun getSelectedCategory(): String = selectedCategory
    fun setSelectedCategory(category: String) {
        selectedCategory = category
    }

    fun getWordsByCategory(category: String): List<Word> {
        // 简化实现，实际应用中可能需要根据分类过滤
        return repository.getAllWords()
    }

    fun getWordById(id: Int): Word? = repository.getWordById(id)
}