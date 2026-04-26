package com.example.test.data

import android.content.Context
import android.content.SharedPreferences
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

class SettingsManager(context: Context) {
    private val prefs: SharedPreferences = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)

    companion object {
        private const val PREFS_NAME = "app_settings"
        private const val KEY_FONT_SIZE = "font_size"
        private const val KEY_DARK_MODE = "dark_mode"
        private const val KEY_NOTIFICATIONS_ENABLED = "notifications_enabled"
        private const val KEY_DAILY_REMINDER_TIME = "daily_reminder_time"

        const val FONT_SIZE_SMALL = 0
        const val FONT_SIZE_MEDIUM = 1
        const val FONT_SIZE_LARGE = 2
    }

    // 字体大小设置
    var fontSize: Int
        get() = prefs.getInt(KEY_FONT_SIZE, FONT_SIZE_MEDIUM)
        set(value) = prefs.edit().putInt(KEY_FONT_SIZE, value).apply()

    // 夜间模式设置
    var darkMode: Boolean
        get() = prefs.getBoolean(KEY_DARK_MODE, false)
        set(value) = prefs.edit().putBoolean(KEY_DARK_MODE, value).apply()

    // 通知设置
    var notificationsEnabled: Boolean
        get() = prefs.getBoolean(KEY_NOTIFICATIONS_ENABLED, true)
        set(value) = prefs.edit().putBoolean(KEY_NOTIFICATIONS_ENABLED, value).apply()

    // 每日提醒时间
    var dailyReminderTime: String
        get() = prefs.getString(KEY_DAILY_REMINDER_TIME, "20:00") ?: "20:00"
        set(value) = prefs.edit().putString(KEY_DAILY_REMINDER_TIME, value).apply()

    // 获取字体大小描述
    fun getFontSizeDescription(): String {
        return when (fontSize) {
            FONT_SIZE_SMALL -> "小"
            FONT_SIZE_MEDIUM -> "中"
            FONT_SIZE_LARGE -> "大"
            else -> "中"
        }
    }

    // 获取实际字体大小
    fun getActualFontSize(): Int {
        return when (fontSize) {
            FONT_SIZE_SMALL -> 14
            FONT_SIZE_MEDIUM -> 16
            FONT_SIZE_LARGE -> 18
            else -> 16
        }
    }

    // 获取标题字体大小
    fun getTitleFontSize(): Int {
        return when (fontSize) {
            FONT_SIZE_SMALL -> 18
            FONT_SIZE_MEDIUM -> 20
            FONT_SIZE_LARGE -> 22
            else -> 20
        }
    }

    // 清除所有设置
    fun clearAll() {
        prefs.edit().clear().apply()
    }
}