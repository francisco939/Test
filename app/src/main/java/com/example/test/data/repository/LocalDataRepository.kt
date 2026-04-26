package com.example.test.data.repository

import android.content.Context
import android.content.SharedPreferences
import com.example.test.data.model.FavoriteWord
import com.example.test.data.model.LearningStats
import com.example.test.data.model.ReviewRecord
import com.example.test.data.model.WrongAnswer
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.map
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class LocalDataRepository(context: Context) {
    private val prefs: SharedPreferences = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
    private val gson = Gson()
    private val dateFormat = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault())

    companion object {
        private const val PREFS_NAME = "local_data"
        private const val KEY_FAVORITES = "favorites"
        private const val KEY_WRONG_ANSWERS = "wrong_answers"
        private const val KEY_LEARNING_STATS = "learning_stats"
        private const val KEY_REVIEW_RECORDS = "review_records"
    }

    // In-memory cache
    private val favoritesCache = MutableStateFlow<List<FavoriteWord>>(loadFavorites())
    private val wrongAnswersCache = MutableStateFlow<List<WrongAnswer>>(loadWrongAnswers())
    private val learningStatsCache = MutableStateFlow<List<LearningStats>>(loadLearningStats())
    private val reviewRecordsCache = MutableStateFlow<List<ReviewRecord>>(loadReviewRecords())

    // Favorite operations
    fun getAllFavorites(): Flow<List<FavoriteWord>> = favoritesCache

    fun isFavorite(wordId: Int): Flow<Boolean> = favoritesCache.map { favorites ->
        favorites.any { it.wordId == wordId }
    }

    fun addFavorite(wordId: Int, word: String, pinyin: String) {
        val currentList = favoritesCache.value.toMutableList()
        if (currentList.none { it.wordId == wordId }) {
            currentList.add(FavoriteWord(wordId, word, pinyin))
            favoritesCache.value = currentList
            saveFavorites(currentList)
        }
    }

    fun removeFavorite(wordId: Int) {
        val currentList = favoritesCache.value.toMutableList()
        currentList.removeAll { it.wordId == wordId }
        favoritesCache.value = currentList
        saveFavorites(currentList)
    }

    fun toggleFavorite(wordId: Int, word: String, pinyin: String): Boolean {
        val currentList = favoritesCache.value.toMutableList()
        val existing = currentList.find { it.wordId == wordId }
        return if (existing != null) {
            currentList.remove(existing)
            favoritesCache.value = currentList
            saveFavorites(currentList)
            false
        } else {
            currentList.add(FavoriteWord(wordId, word, pinyin))
            favoritesCache.value = currentList
            saveFavorites(currentList)
            true
        }
    }

    fun getFavoriteCount(): Flow<Int> = favoritesCache.map { it.size }

    private fun loadFavorites(): List<FavoriteWord> {
        val json = prefs.getString(KEY_FAVORITES, null) ?: return emptyList()
        val type = object : TypeToken<List<FavoriteWord>>() {}.type
        return try {
            gson.fromJson(json, type) ?: emptyList()
        } catch (e: Exception) {
            emptyList()
        }
    }

    private fun saveFavorites(favorites: List<FavoriteWord>) {
        prefs.edit().putString(KEY_FAVORITES, gson.toJson(favorites)).apply()
    }

    // Wrong answer operations
    fun getAllWrongAnswers(): Flow<List<WrongAnswer>> = wrongAnswersCache

    fun isWrongAnswer(wordId: Int): Flow<Boolean> = wrongAnswersCache.map { wrongAnswers ->
        wrongAnswers.any { it.wordId == wordId }
    }

    fun addWrongAnswer(
        wordId: Int,
        word: String,
        pinyin: String,
        userAnswer: Int,
        correctAnswer: Int,
        questionContent: String
    ) {
        val currentList = wrongAnswersCache.value.toMutableList()
        // Remove existing wrong answer for this word if any
        currentList.removeAll { it.wordId == wordId }
        currentList.add(
            WrongAnswer(
                wordId = wordId,
                word = word,
                pinyin = pinyin,
                userAnswer = userAnswer,
                correctAnswer = correctAnswer,
                questionContent = questionContent
            )
        )
        wrongAnswersCache.value = currentList
        saveWrongAnswers(currentList)
    }

    fun removeWrongAnswer(wordId: Int) {
        val currentList = wrongAnswersCache.value.toMutableList()
        currentList.removeAll { it.wordId == wordId }
        wrongAnswersCache.value = currentList
        saveWrongAnswers(currentList)
    }

    fun clearAllWrongAnswers() {
        wrongAnswersCache.value = emptyList()
        saveWrongAnswers(emptyList())
    }

    fun getWrongAnswerCount(): Flow<Int> = wrongAnswersCache.map { it.size }

    private fun loadWrongAnswers(): List<WrongAnswer> {
        val json = prefs.getString(KEY_WRONG_ANSWERS, null) ?: return emptyList()
        val type = object : TypeToken<List<WrongAnswer>>() {}.type
        return try {
            gson.fromJson(json, type) ?: emptyList()
        } catch (e: Exception) {
            emptyList()
        }
    }

    private fun saveWrongAnswers(wrongAnswers: List<WrongAnswer>) {
        prefs.edit().putString(KEY_WRONG_ANSWERS, gson.toJson(wrongAnswers)).apply()
    }

    // Learning stats operations
    private fun getTodayDate(): String = dateFormat.format(Date())

    fun recordPracticeResult(correct: Int, wrong: Int) {
        val today = getTodayDate()
        val currentList = learningStatsCache.value.toMutableList()
        val existingIndex = currentList.indexOfFirst { it.date == today }

        if (existingIndex >= 0) {
            val existing = currentList[existingIndex]
            currentList[existingIndex] = existing.copy(
                practiceCount = existing.practiceCount + 1,
                correctCount = existing.correctCount + correct,
                wrongCount = existing.wrongCount + wrong,
                lastPracticeTime = System.currentTimeMillis()
            )
        } else {
            currentList.add(
                LearningStats(
                    date = today,
                    practiceCount = 1,
                    correctCount = correct,
                    wrongCount = wrong,
                    totalTime = 0,
                    lastPracticeTime = System.currentTimeMillis()
                )
            )
        }

        learningStatsCache.value = currentList
        saveLearningStats(currentList)
    }

    fun addLearningTime(timeMillis: Long) {
        val today = getTodayDate()
        val currentList = learningStatsCache.value.toMutableList()
        val existingIndex = currentList.indexOfFirst { it.date == today }

        if (existingIndex >= 0) {
            val existing = currentList[existingIndex]
            currentList[existingIndex] = existing.copy(
                totalTime = existing.totalTime + timeMillis
            )
        } else {
            currentList.add(
                LearningStats(
                    date = today,
                    practiceCount = 0,
                    correctCount = 0,
                    wrongCount = 0,
                    totalTime = timeMillis,
                    lastPracticeTime = System.currentTimeMillis()
                )
            )
        }

        learningStatsCache.value = currentList
        saveLearningStats(currentList)
    }

    fun getRecentStats(days: Int = 7): Flow<List<LearningStats>> = MutableStateFlow(
        learningStatsCache.value.takeLast(days)
    )

    fun getAllStats(): Flow<List<LearningStats>> = learningStatsCache

    fun getTotalPracticeCount(): Flow<Int> = learningStatsCache.map { stats ->
        stats.sumOf { it.practiceCount }
    }

    fun getTotalCorrectCount(): Flow<Int> = learningStatsCache.map { stats ->
        stats.sumOf { it.correctCount }
    }

    fun getTotalWrongCount(): Flow<Int> = learningStatsCache.map { stats ->
        stats.sumOf { it.wrongCount }
    }

    fun getAverageAccuracy(): Flow<Float> = learningStatsCache.map { stats ->
        val totalPractice = stats.sumOf { it.practiceCount }
        val totalCorrect = stats.sumOf { it.correctCount }
        if (totalPractice > 0) {
            (totalCorrect.toFloat() / totalPractice.toFloat()) * 100
        } else {
            0f
        }
    }

    fun getTodayStats(): LearningStats? {
        val today = getTodayDate()
        return learningStatsCache.value.find { it.date == today }
    }

    fun getStatsByDate(date: String): LearningStats? {
        return learningStatsCache.value.find { it.date == date }
    }

    private fun loadLearningStats(): List<LearningStats> {
        val json = prefs.getString(KEY_LEARNING_STATS, null) ?: return emptyList()
        val type = object : TypeToken<List<LearningStats>>() {}.type
        return try {
            gson.fromJson(json, type) ?: emptyList()
        } catch (e: Exception) {
            emptyList()
        }
    }

    private fun saveLearningStats(stats: List<LearningStats>) {
        prefs.edit().putString(KEY_LEARNING_STATS, gson.toJson(stats)).apply()
    }

    // Review record operations
    fun getAllReviewRecords(): Flow<List<ReviewRecord>> = reviewRecordsCache

    fun getDueReviewRecords(): Flow<List<ReviewRecord>> = reviewRecordsCache.map { records ->
        val currentTime = System.currentTimeMillis()
        records.filter { it.nextReviewTime <= currentTime }
    }

    fun getReviewCount(): Flow<Int> = reviewRecordsCache.map { it.size }

    fun addReviewRecord(wordId: Int, word: String, pinyin: String) {
        val currentList = reviewRecordsCache.value.toMutableList()
        val existingIndex = currentList.indexOfFirst { it.wordId == wordId }
        
        if (existingIndex >= 0) {
            // Update existing record
            val existing = currentList[existingIndex]
            val updated = existing.copy(
                reviewCount = existing.reviewCount + 1,
                lastReviewTime = System.currentTimeMillis(),
                nextReviewTime = ReviewRecord.calculateNextReviewTime(existing.reviewCount + 1)
            )
            currentList[existingIndex] = updated
        } else {
            // Add new record
            currentList.add(ReviewRecord(wordId, word, pinyin))
        }
        
        reviewRecordsCache.value = currentList
        saveReviewRecords(currentList)
    }

    fun updateReviewRecord(wordId: Int, ease: Int) {
        // Ease: 0=difficult, 1=normal, 2=easy
        val currentList = reviewRecordsCache.value.toMutableList()
        val existingIndex = currentList.indexOfFirst { it.wordId == wordId }
        
        if (existingIndex >= 0) {
            val existing = currentList[existingIndex]
            var newEaseFactor = existing.easeFactor
            
            when (ease) {
                0 -> newEaseFactor -= 0.2
                2 -> newEaseFactor += 0.1
            }
            
            // Clamp ease factor between 1.3 and 2.5
            newEaseFactor = newEaseFactor.coerceIn(1.3, 2.5)
            
            val newInterval = when (existing.reviewCount) {
                0 -> 1
                1 -> 6
                else -> (existing.interval * newEaseFactor).toInt()
            }
            
            val updated = existing.copy(
                reviewCount = existing.reviewCount + 1,
                lastReviewTime = System.currentTimeMillis(),
                nextReviewTime = System.currentTimeMillis() + newInterval * 24 * 60 * 60 * 1000,
                easeFactor = newEaseFactor,
                interval = newInterval
            )
            
            currentList[existingIndex] = updated
            reviewRecordsCache.value = currentList
            saveReviewRecords(currentList)
        }
    }

    fun removeReviewRecord(wordId: Int) {
        val currentList = reviewRecordsCache.value.toMutableList()
        currentList.removeAll { it.wordId == wordId }
        reviewRecordsCache.value = currentList
        saveReviewRecords(currentList)
    }

    fun clearAllReviewRecords() {
        reviewRecordsCache.value = emptyList()
        saveReviewRecords(emptyList())
    }

    private fun loadReviewRecords(): List<ReviewRecord> {
        val json = prefs.getString(KEY_REVIEW_RECORDS, null) ?: return emptyList()
        val type = object : TypeToken<List<ReviewRecord>>() {}.type
        return try {
            gson.fromJson(json, type) ?: emptyList()
        } catch (e: Exception) {
            emptyList()
        }
    }

    private fun saveReviewRecords(records: List<ReviewRecord>) {
        prefs.edit().putString(KEY_REVIEW_RECORDS, gson.toJson(records)).apply()
    }
}