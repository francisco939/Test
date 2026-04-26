package com.example.test.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.size
import com.example.test.data.SettingsManager

@Composable
fun SettingsScreen(
    onBackClick: () -> Unit
) {
    val context = LocalContext.current
    val settingsManager = remember { SettingsManager(context) }

    // 字体大小选项：小、中、大
    val fontSizeOptions = listOf("小", "中", "大")
    var currentFontSizeIndex by remember { mutableStateOf(settingsManager.fontSize) }

    // 夜间模式状态
    var isDarkMode by remember { mutableStateOf(settingsManager.darkMode) }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(20.dp)
    ) {
        // 头部返回按钮和标题
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 20.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(onClick = onBackClick) {
                Icon(
                    painter = painterResource(id = android.R.drawable.ic_menu_revert),
                    contentDescription = "返回"
                )
            }
            Text(
                text = "设置",
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF1F2937)
            )
            Spacer(modifier = Modifier.width(48.dp))
        }

        // 设置选项卡片
        Card(
            modifier = Modifier
                .fillMaxWidth(),
            shape = RoundedCornerShape(12.dp),
            colors = CardDefaults.cardColors(
                containerColor = Color.White
            ),
            elevation = CardDefaults.cardElevation(2.dp)
        ) {
            SettingItem(
                title = "字体大小",
                value = fontSizeOptions[currentFontSizeIndex],
                onClick = {
                    // 循环切换字体大小
                    currentFontSizeIndex = (currentFontSizeIndex + 1) % fontSizeOptions.size
                    settingsManager.fontSize = currentFontSizeIndex
                }
            )
            SettingItem(
                title = "夜间模式",
                value = if (isDarkMode) "开启" else "关闭",
                onClick = {
                    // 切换夜间模式
                    isDarkMode = !isDarkMode
                    settingsManager.darkMode = isDarkMode
                    // 重新创建 Activity 以应用主题
                    (context as? android.app.Activity)?.recreate()
                }
            )
            SettingItem(
                title = "清除缓存",
                value = "点击清除",
                onClick = {
                    // 清除缓存
                    settingsManager.clearAll()
                }
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        // 版本信息
        Text(
            text = "版本 1.0.0",
            fontSize = 12.sp,
            color = Color(0xFF9CA3AF),
            modifier = Modifier.padding(top = 16.dp)
        )
    }
}

@Composable
private fun SettingItem(
    title: String,
    value: String,
    onClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp)
            .clickable { onClick() },
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = title,
            fontSize = 15.sp,
            color = Color(0xFF1F2937)
        )
        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = value,
                fontSize = 15.sp,
                color = Color(0xFF6B7280)
            )
            Spacer(modifier = Modifier.width(8.dp))
            Icon(
                painter = painterResource(id = android.R.drawable.ic_media_play),
                contentDescription = "进入",
                modifier = Modifier.size(20.dp),
                tint = Color(0xFF6B7280)
            )
        }
    }
}
