package com.example.test.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.foundation.clickable
import androidx.compose.foundation.shape.CircleShape
import com.example.test.viewmodel.ProfileViewModel
import com.example.test.ui.theme.Green40

@Composable
fun ProfileScreen(
    viewModel: ProfileViewModel,
    onNavigateToFavorites: () -> Unit,
    onNavigateToWrongBook: () -> Unit,
    onNavigateToSettings: () -> Unit,
    onNavigateToLearningAnalytics: () -> Unit
) {
    val user = viewModel.getUser()
    var showEditDialog by remember { mutableStateOf(false) }
    var newUserName by remember { mutableStateOf(user.name) }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(20.dp)
    ) {
        // 页面标题
        Text(
            text = "个人中心",
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold,
            color = Green40,
            modifier = Modifier.padding(bottom = 20.dp)
        )

        // 用户信息卡片
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 20.dp),
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(
                containerColor = Color(0xFFE8F5E8)
            ),
            elevation = CardDefaults.cardElevation(4.dp)
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(20.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                // 用户头像（可点击修改名称）
                Surface(
                    modifier = Modifier
                        .size(80.dp)
                        .clickable { showEditDialog = true },
                    shape = CircleShape,
                    color = Green40
                ) {
                    Column(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center
                    ) {
                        Text(
                            text = user.name.substring(0, 1),
                            fontSize = 32.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.White
                        )
                    }
                }
                Spacer(modifier = Modifier.width(16.dp))
                // 用户信息
                Column() {
                    Text(
                        text = user.name,
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF2E7D32)
                    )
                    Text(
                        text = "每日坚持学习",
                        fontSize = 14.sp,
                        color = Color(0xFF66BB6A)
                    )
                }
            }
        }

        // 编辑用户名对话框
        if (showEditDialog) {
            androidx.compose.material3.AlertDialog(
                onDismissRequest = { showEditDialog = false },
                title = { Text(text = "修改用户名") },
                text = {
                    androidx.compose.material3.OutlinedTextField(
                        value = newUserName,
                        onValueChange = { newUserName = it },
                        label = { Text(text = "用户名") }
                    )
                },
                confirmButton = {
                    androidx.compose.material3.Button(
                        onClick = {
                            // 这里可以添加修改用户名的逻辑
                            showEditDialog = false
                        }
                    ) {
                        Text(text = "确定")
                    }
                },
                dismissButton = {
                    androidx.compose.material3.Button(
                        onClick = {
                            showEditDialog = false
                            newUserName = user.name
                        }
                    ) {
                        Text(text = "取消")
                    }
                }
            )
        }

        // 学习统计卡片
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 24.dp)
                .clickable { onNavigateToLearningAnalytics() },
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(
                containerColor = Color.White
            ),
            elevation = CardDefaults.cardElevation(4.dp)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(20.dp)
            ) {
                Text(
                    text = "今日练习",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    color = Green40,
                    modifier = Modifier.padding(bottom = 16.dp)
                )
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = androidx.compose.foundation.layout.Arrangement.SpaceAround,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    StatItem(
                        icon = android.R.drawable.ic_menu_today,
                        value = user.learningDays.toString(),
                        label = "学习天数"
                    )
                    StatItem(
                        icon = android.R.drawable.checkbox_on_background,
                        value = user.totalQuestions.toString(),
                        label = "累计答题"
                    )
                    StatItem(
                        icon = android.R.drawable.ic_menu_view,
                        value = "${user.correctRate}%",
                        label = "正确率"
                    )
                }
            }
        }

        // 功能菜单卡片
        Card(
            modifier = Modifier
                .fillMaxWidth(),
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(
                containerColor = Color.White
            ),
            elevation = CardDefaults.cardElevation(4.dp)
        ) {
            MenuItem(
                icon = android.R.drawable.btn_star_big_on,
                title = "我的收藏",
                onClick = onNavigateToFavorites
            )
            MenuItem(
                icon = android.R.drawable.ic_delete,
                title = "错题本",
                onClick = onNavigateToWrongBook
            )
            MenuItem(
                icon = android.R.drawable.ic_menu_preferences,
                title = "设置",
                onClick = onNavigateToSettings
            )
        }
    }
}

@Composable
private fun StatItem(
    icon: Int,
    value: String,
    label: String
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Icon(
            painter = painterResource(id = icon),
            contentDescription = label,
            modifier = Modifier.size(24.dp),
            tint = Green40
        )
        Text(
            text = value,
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold,
            color = Green40,
            modifier = Modifier.padding(top = 4.dp)
        )
        Text(
            text = label,
            fontSize = 12.sp,
            color = Color(0xFF66BB6A),
            modifier = Modifier.padding(top = 2.dp)
        )
    }
}

@Composable
private fun MenuItem(
    icon: Int,
    title: String,
    onClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp)
            .clickable { onClick() },
        horizontalArrangement = androidx.compose.foundation.layout.Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                painter = painterResource(id = icon),
                contentDescription = title,
                modifier = Modifier.size(24.dp),
                tint = Green40
            )
            Spacer(modifier = Modifier.width(12.dp))
            Text(
                text = title,
                fontSize = 16.sp,
                color = Color(0xFF2E7D32)
            )
        }
        Icon(
            painter = painterResource(id = android.R.drawable.ic_media_play),
            contentDescription = "进入",
            modifier = Modifier.size(20.dp),
            tint = Color(0xFF66BB6A)
        )
    }
}
