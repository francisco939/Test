package com.example.test.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.test.data.model.LearningCurvePoint
import com.example.test.data.model.LearningRecord
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class LearningViewModel : ViewModel() {
    private val _learningRecords = MutableStateFlow<List<LearningRecord>>(emptyList())
    val learningRecords: StateFlow<List<LearningRecord>> = _learningRecords.asStateFlow()

    private val _learningCurveData = MutableStateFlow<List<LearningCurvePoint>>(emptyList())
    val learningCurveData: StateFlow<List<LearningCurvePoint>> = _learningCurveData.asStateFlow()

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()

    fun loadLearningData() {
        _isLoading.value = true
        viewModelScope.launch {
            delay(800) // 模拟网络请求
            val records = generateSampleData()
            _learningRecords.value = records
            _learningCurveData.value = generateLearningCurveData(records)
            _isLoading.value = false
        }
    }

    private fun generateSampleData(): List<LearningRecord> {
        return listOf(
            LearningRecord("2024-04-20", 1200000, 10, 0.9f, 90),
            LearningRecord("2024-04-21", 900000, 8, 0.875f, 88),
            LearningRecord("2024-04-22", 1500000, 12, 0.9167f, 92),
            LearningRecord("2024-04-23", 1000000, 9, 0.8889f, 89),
            LearningRecord("2024-04-24", 1300000, 11, 0.9091f, 91),
            LearningRecord("2024-04-25", 1100000, 10, 0.9f, 90),
            LearningRecord("2024-04-26", 1400000, 12, 0.9167f, 92)
        )
    }

    private fun generateLearningCurveData(records: List<LearningRecord>): List<LearningCurvePoint> {
        return records.mapIndexed { index, record ->
            LearningCurvePoint(
                day = index + 1,
                date = record.date.substring(5),
                value = record.correctRate * 100
            )
        }
    }
}
