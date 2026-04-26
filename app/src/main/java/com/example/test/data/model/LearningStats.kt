package com.example.test.data.model

data class LearningStats(
    val date: String, // 格式: yyyy-MM-dd
    val practiceCount: Int = 0, // 练习次数
    val correctCount: Int = 0, // 正确次数
    val wrongCount: Int = 0, // 错误次数
    val totalTime: Long = 0, // 学习时长（毫秒）
    val lastPracticeTime: Long = 0 // 最后练习时间
)