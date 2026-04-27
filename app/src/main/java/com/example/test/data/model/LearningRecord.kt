package com.example.test.data.model

data class LearningRecord(
    val date: String,
    val duration: Long, // 学习时长（毫秒）
    val completedExercises: Int, // 完成练习数
    val correctRate: Float, // 正确率
    val score: Int // 得分
)

data class LearningCurvePoint(
    val day: Int, // 学习天数
    val date: String,
    val value: Float // 学习指标值（正确率）
)
