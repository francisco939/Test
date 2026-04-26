package com.example.test.data.model

/**
 * 复习记录模型，用于记忆曲线算法
 */
data class ReviewRecord(
    val wordId: Int,
    val word: String,
    val pinyin: String,
    val reviewCount: Int = 0,  // 复习次数
    val lastReviewTime: Long = System.currentTimeMillis(),  // 上次复习时间
    val nextReviewTime: Long = calculateNextReviewTime(0),  // 下次复习时间
    val easeFactor: Double = 2.5,  // 容易因子，初始值2.5
    val interval: Int = 1  // 复习间隔（天）
) {
    companion object {
        /**
         * 计算下次复习时间
         * 基于SM-2算法的简化版本
         */
        fun calculateNextReviewTime(reviewCount: Int): Long {
            val interval = when (reviewCount) {
                0 -> 1  // 第一次复习后1天
                1 -> 6  // 第二次复习后6天
                else -> 6 * (reviewCount - 1)  // 后续按6的倍数递增
            }
            return System.currentTimeMillis() + interval * 24 * 60 * 60 * 1000
        }
    }
}