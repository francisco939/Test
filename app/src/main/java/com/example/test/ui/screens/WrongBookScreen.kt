package com.example.test.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.test.data.model.WrongAnswer
import com.example.test.viewmodel.ProfileViewModel

@Composable
fun WrongBookScreen(
    viewModel: ProfileViewModel,
    onBackClick: () -> Unit
) {
    val wrongAnswersFlow = viewModel.getWrongAnswers()
    val wrongAnswers = wrongAnswersFlow?.collectAsState(initial = emptyList())?.value ?: emptyList()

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
                text = "错题本",
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF1F2937)
            )
            Spacer(modifier = Modifier.width(48.dp))
        }

        // 错题列表
        if (wrongAnswers.isEmpty()) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(48.dp, 20.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Text(
                    text = "暂无错题记录",
                    fontSize = 15.sp,
                    color = Color(0xFF6B7280)
                )
            }
        } else {
            LazyColumn(
                modifier = Modifier.fillMaxWidth()
            ) {
                items(wrongAnswers) { wrongAnswer ->
                    WrongAnswerCard(
                        wrongAnswer = wrongAnswer,
                        onRemove = { viewModel.removeWrongAnswer(wrongAnswer.wordId) }
                    )
                }
            }
        }
    }
}

@Composable
fun WrongAnswerCard(
    wrongAnswer: WrongAnswer,
    onRemove: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(bottom = 12.dp),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color.White
        ),
        elevation = CardDefaults.cardElevation(1.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = wrongAnswer.word,
                        fontSize = 15.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = Color(0xFF1F2937)
                    )
                    Text(
                        text = wrongAnswer.pinyin,
                        fontSize = 12.sp,
                        color = Color(0xFF9CA3AF)
                    )
                }
                IconButton(onClick = onRemove) {
                    Icon(
                        painter = painterResource(id = android.R.drawable.ic_delete),
                        contentDescription = "删除",
                        tint = Color(0xFFF87272)
                    )
                }
            }
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = "错误答案: ${wrongAnswer.questionContent}",
                fontSize = 14.sp,
                color = Color(0xFFF87272),
                modifier = Modifier.padding(bottom = 8.dp)
            )
            Text(
                text = "正确答案: 正确",
                fontSize = 14.sp,
                color = Color(0xFF10B981)
            )
        }
    }
}
