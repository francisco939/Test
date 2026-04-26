package com.example.test.viewmodel

import androidx.lifecycle.ViewModel
import com.example.test.data.model.FavoriteWord
import com.example.test.data.model.LearningStats
import com.example.test.data.model.ReviewRecord
import com.example.test.data.model.User
import com.example.test.data.model.Word
import com.example.test.data.model.WrongAnswer
import com.example.test.data.model.WrongQuestion
import com.example.test.data.repository.LocalDataRepository
import com.example.test.data.repository.WordRepository
import kotlinx.coroutines.flow.Flow

class ProfileViewModel(
    private val repository: WordRepository,
    private val localDataRepository: LocalDataRepository? = null
) : ViewModel() {
    fun getUser(): User = repository.getUser()

    // 收藏操作
    fun getFavoriteWords(): Flow<List<FavoriteWord>>? = localDataRepository?.getAllFavorites()

    fun getFavoriteCount(): Flow<Int>? = localDataRepository?.getFavoriteCount()

    fun isFavorite(wordId: Int): Flow<Boolean>? = localDataRepository?.isFavorite(wordId)

    fun toggleFavorite(wordId: Int, word: String, pinyin: String) {
        localDataRepository?.toggleFavorite(wordId, word, pinyin)
    }

    // 错题本操作
    fun getWrongAnswers(): Flow<List<WrongAnswer>>? = localDataRepository?.getAllWrongAnswers()

    fun getWrongAnswerCount(): Flow<Int>? = localDataRepository?.getWrongAnswerCount()

    fun removeWrongAnswer(wordId: Int) {
        localDataRepository?.removeWrongAnswer(wordId)
    }

    fun clearAllWrongAnswers() {
        localDataRepository?.clearAllWrongAnswers()
    }

    // 学习统计操作
    fun getRecentStats(days: Int = 7): Flow<List<LearningStats>>? =
        localDataRepository?.getRecentStats(days)

    fun getAllStats(): Flow<List<LearningStats>>? = localDataRepository?.getAllStats()

    fun getTotalPracticeCount(): Flow<Int>? = localDataRepository?.getTotalPracticeCount()

    fun getTotalCorrectCount(): Flow<Int>? = localDataRepository?.getTotalCorrectCount()

    fun getTotalWrongCount(): Flow<Int>? = localDataRepository?.getTotalWrongCount()

    fun getAverageAccuracy(): Flow<Float>? = localDataRepository?.getAverageAccuracy()

    // 兼容旧接口
    fun getFavorites(): List<Word> {
        return repository.getAllWords().filter { repository.getFavorites().contains(it.id) }
    }

    fun getWrongList(): List<WrongQuestion> = repository.getWrongList()

    fun isFavoriteOld(wordId: Int): Boolean = repository.getFavorites().contains(wordId)

    fun getWordById(id: Int): Word? = repository.getWordById(id)

    // 复习操作
    fun getDueReviewRecords(): Flow<List<ReviewRecord>>? = localDataRepository?.getDueReviewRecords()

    fun getAllReviewRecords(): Flow<List<ReviewRecord>>? = localDataRepository?.getAllReviewRecords()

    fun getReviewCount(): Flow<Int>? = localDataRepository?.getReviewCount()

    fun addReviewRecord(wordId: Int, word: String, pinyin: String) {
        localDataRepository?.addReviewRecord(wordId, word, pinyin)
    }

    fun updateReviewRecord(wordId: Int, ease: Int) {
        localDataRepository?.updateReviewRecord(wordId, ease)
    }

    fun removeReviewRecord(wordId: Int) {
        localDataRepository?.removeReviewRecord(wordId)
    }

    fun clearAllReviewRecords() {
        localDataRepository?.clearAllReviewRecords()
    }
}