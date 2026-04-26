package com.example.test.viewmodel

import androidx.lifecycle.ViewModel
import com.example.test.data.model.Word
import com.example.test.data.repository.WordRepository

class SearchViewModel(private val repository: WordRepository) : ViewModel() {
    private var searchKeyword: String = ""
    private var searchResults: List<Word> = emptyList()

    fun getRecentSearches(): List<String> = repository.getRecentSearches()
    fun getHotWords(): List<String> = repository.getHotWords()
    fun getSearchResults(): List<Word> = searchResults
    fun getSearchKeyword(): String = searchKeyword

    fun performSearch(keyword: String) {
        searchKeyword = keyword
        searchResults = if (keyword.isBlank()) {
            emptyList()
        } else {
            repository.searchWords(keyword)
        }
    }

    fun clearSearch() {
        searchKeyword = ""
        searchResults = emptyList()
    }

    fun getWordById(id: Int): Word? = repository.getWordById(id)
}