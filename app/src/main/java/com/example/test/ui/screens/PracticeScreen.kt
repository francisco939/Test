package com.example.test.ui.screens

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.animateContentSize
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.tween
import androidx.compose.animation.core.spring
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectHorizontalDragGestures
import androidx.compose.ui.graphics.Brush
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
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
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.foundation.clickable
import androidx.compose.foundation.shape.CircleShape
import com.example.test.viewmodel.PracticeViewModel
import com.example.test.ui.theme.Green40
import com.example.test.data.repository.WordRepository

@Composable
fun PracticeScreen(
    viewModel: PracticeViewModel,
    onNavigateToResult: () -> Unit,
    onNavigateToWordDetail: (Int) -> Unit,
    onBackClick: () -> Unit
) {
    val currentQuestion = viewModel.getCurrentQuestion()
    val currentIndex = viewModel.getCurrentQuestionIndex()
    val totalQuestions = viewModel.getTotalQuestions()
    val selectedOption = viewModel.getSelectedOption()
    val answerSubmitted = viewModel.isAnswerSubmitted()
    val progress = ((currentIndex + 1).toFloat() / totalQuestions.toFloat()) * 100

    val scrollState = rememberScrollState()
    var dragOffset by remember { mutableStateOf(0f) }
    var isDragging by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(Color(0xFFF5F5F5), Color(0xFFEEEEEE))
                )
            )
            .padding(20.dp)
            .verticalScroll(scrollState)
            .pointerInput(Unit) {
                detectHorizontalDragGestures(
                    onDragStart = { isDragging = true },
                    onDragEnd = {
                        isDragging = false
                        if (dragOffset > 100) {
                            viewModel.goToPreviousQuestion()
                        } else if (dragOffset < -100) {
                            viewModel.goToNextQuestion()
                        }
                        dragOffset = 0f
                    },
                    onDragCancel = {
                        isDragging = false
                        dragOffset = 0f
                    },
                    onHorizontalDrag = { change, dragAmount ->
                        dragOffset += dragAmount
                        change.consume()
                    }
                )
            },
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // 顶部栏（返回按钮 + 圆形进度指示器）
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 20.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // 返回按钮
            Box(
                modifier = Modifier
                    .size(48.dp)
                    .clickable {
                        onBackClick()
                    }
            ) {
                Icon(
                    painter = painterResource(id = android.R.drawable.ic_menu_revert),
                    contentDescription = "返回",
                    modifier = Modifier
                        .size(24.dp)
                        .align(Alignment.Center),
                    tint = Green40
                )
            }
            
            // 圆形进度指示器
            Box(
                modifier = Modifier
                    .weight(1f)
                    .size(160.dp),
                contentAlignment = Alignment.Center
            ) {
            // 背景圆环
            Surface(
                modifier = Modifier.size(140.dp),
                shape = CircleShape,
                color = Color(0xFFE8F5E8)
            ) {}
            // 前景内容
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Surface(
                    modifier = Modifier.size(80.dp),
                    shape = CircleShape,
                    color = Green40
                ) {
                    Column(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center
                    ) {
                        Icon(
                            painter = painterResource(id = android.R.drawable.ic_menu_today),
                            contentDescription = "每日一练",
                            modifier = Modifier.size(40.dp),
                            tint = Color.White
                        )
                    }
                }
                Spacer(modifier = Modifier.height(16.dp))
                Text(
                    text = "每日一练",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = Green40
                )
            }
        }
        }

        // 题目进度
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "今日 ${currentIndex + 1}/$totalQuestions 题",
                fontSize = 15.sp,
                color = Green40
            )
        }

        // 进度指示器
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically
        ) {
            repeat(totalQuestions) {index ->
                Surface(
                    modifier = Modifier
                        .size(8.dp)
                        .padding(horizontal = 4.dp),
                    shape = CircleShape,
                    color = if (index < currentIndex + 1) Green40 else Color(0xFFE8F5E8)
                ) {}
            }
        }

        Spacer(modifier = Modifier.height(32.dp))

        // 词语卡片
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 8.dp),
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(
                containerColor = Color.White
            ),
            elevation = CardDefaults.cardElevation(4.dp)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(20.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = currentQuestion.word,
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold,
                    color = Green40
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = currentQuestion.pinyin,
                    fontSize = 14.sp,
                    color = Color(0xFF66BB6A)
                )
            }
        }

        // 题目提示
        Text(
            text = "请选出使用正确的句子",
            fontSize = 16.sp,
            color = Green40,
            modifier = Modifier.padding(vertical = 20.dp)
        )

        // 选项列表
        currentQuestion.options.forEachIndexed { index, option ->
            val isSelected = selectedOption == index
            val isCorrectOption = index == viewModel.getCorrectAnswerIndex()
            val isWrongOption = answerSubmitted && isSelected && !isCorrectOption

            val backgroundColor by animateColorAsState(
                targetValue = when {
                    isSelected && answerSubmitted && isCorrectOption -> Color(0xFFE8F5E8)
                    isSelected && answerSubmitted && isWrongOption -> Color(0xFFFFEBEE)
                    isSelected -> Color(0xFFE8F5E8)
                    else -> Color.White
                },
                animationSpec = tween(300)
            )

            val borderColor by animateColorAsState(
                targetValue = when {
                    isSelected -> Green40
                    else -> Color.LightGray
                },
                animationSpec = tween(300)
            )

            val elevation by animateDpAsState(
                targetValue = if (isSelected) 4.dp else 1.dp,
                animationSpec = tween(300)
            )

            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 16.dp)
                    .clickable {
                        if (!answerSubmitted) {
                            viewModel.selectOption(index)
                        }
                    }
                    .animateContentSize(),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(
                    containerColor = backgroundColor
                ),
                elevation = CardDefaults.cardElevation(elevation)
            ) {
                Text(
                    text = "${('A' + index)}. $option",
                    fontSize = 16.sp,
                    color = Color(0xFF2E7D32),
                    modifier = Modifier.padding(20.dp)
                )
            }
        }

        // 答题反馈
        if (answerSubmitted) {
            val correctOptionText = currentQuestion.options[viewModel.getCorrectAnswerIndex()]
            val explanation = viewModel.getAnswerExplanation()
            val isCorrect = selectedOption == viewModel.getCorrectAnswerIndex()

            Column(modifier = Modifier.padding(top = 20.dp)) {
                if (isCorrect) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "回答正确",
                            fontSize = 15.sp,
                            color = Color(0xFF36D399),
                            fontWeight = FontWeight.Bold
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = "👍 很棒",
                            fontSize = 13.sp,
                            color = Color(0xFF36D399)
                        )
                    }
                } else {
                    Text(
                        text = "回答错误",
                        fontSize = 15.sp,
                        color = Color(0xFFF87272),
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(bottom = 8.dp)
                    )
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(12.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = Color(0xFFFFF1F0)
                        )
                    ) {
                        Column(modifier = Modifier.padding(12.dp)) {
                            Text(
                                text = "✅ 正确：$correctOptionText",
                                fontSize = 13.sp,
                                color = Color(0xFF6B7280),
                                modifier = Modifier.padding(bottom = 4.dp)
                            )
                            Text(
                                text = "📘 $explanation",
                                fontSize = 13.sp,
                                color = Color(0xFF6B7280)
                            )
                        }
                    }
                }
            }
        }

        // 底部按钮
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 32.dp),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Button(
                onClick = {
                    viewModel.goToPreviousQuestion()
                },
                modifier = Modifier.weight(1f),
                enabled = currentIndex > 0,
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color.Transparent,
                    contentColor = Green40
                ),
                border = ButtonDefaults.outlinedButtonBorder
            ) {
                Text(text = "上一题")
            }

            Spacer(modifier = Modifier.width(16.dp))

            if (!answerSubmitted) {
                Button(
                    onClick = {
                        viewModel.submitAnswer()
                    },
                    modifier = Modifier.weight(1f),
                    enabled = selectedOption != null,
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Green40,
                        contentColor = Color.White
                    )
                ) {
                    Text(text = "提交")
                }
            } else {
                Button(
                    onClick = {
                        if (viewModel.isLastQuestion()) {
                            // 重置练习
                            viewModel.reset()
                        } else {
                            viewModel.goToNextQuestion()
                        }
                    },
                    modifier = Modifier.weight(1f),
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Green40,
                        contentColor = Color.White
                    )
                ) {
                    Text(text = if (viewModel.isLastQuestion()) "再来一次" else "下一题")
                }
            }
        }

        // 显示分数（当完成所有题目时）
        if (viewModel.isLastQuestion() && answerSubmitted) {
            val score = viewModel.calculateScore()
            Spacer(modifier = Modifier.height(32.dp))
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(
                    containerColor = Color(0xFFE8F5E8)
                ),
                elevation = CardDefaults.cardElevation(4.dp)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(24.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = "练习完成！",
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold,
                        color = Green40,
                        modifier = Modifier.padding(bottom = 16.dp)
                    )
                    Text(
                        text = "得分：${score.first}/${score.second}",
                        fontSize = 24.sp,
                        fontWeight = FontWeight.Bold,
                        color = Green40,
                        modifier = Modifier.padding(bottom = 8.dp)
                    )
                    Text(
                        text = "正确率：${(score.first.toFloat() / score.second.toFloat() * 100).toInt()}%",
                        fontSize = 16.sp,
                        color = Color(0xFF66BB6A)
                    )
                }
            }
        }
    }
}

// 预览函数
@Composable
@androidx.compose.ui.tooling.preview.Preview(showBackground = true, name = "Practice Screen Preview")
fun PracticeScreenPreview() {
    // 创建一个模拟的 PracticeViewModel 用于预览
    val mockViewModel = object : PracticeViewModel(WordRepository()) {
        override fun getCurrentQuestion(): com.example.test.data.model.Question {
            return com.example.test.data.model.Question(
                wordId = 1,
                word = "一心一意",
                pinyin = "yī xīn yī yì",
                options = listOf(
                    "他做事情总是一心一意，从不马虎。",
                    "他一心一意地同时做三件事。",
                    "只有一心一意才能把字写歪。",
                    "他一边看电视一边一心一意。"
                ),
                correct = 0,
                explanation = "心思、意念专一。"
            )
        }
        override fun getCurrentQuestionIndex(): Int = 0
        override fun getTotalQuestions(): Int = 1
        override fun getSelectedOption(): Int? = null
        override fun isAnswerSubmitted(): Boolean = false
        override fun selectOption(optionIndex: Int) {}
        override fun submitAnswer(): Boolean = true
        override fun goToPreviousQuestion() {}
        override fun goToNextQuestion() {}
        override fun isLastQuestion(): Boolean = true
        override fun getCorrectAnswerIndex(): Int = 0
        override fun getAnswerExplanation(): String = "心思、意念专一。"
        override fun calculateScore(): Pair<Int, Int> = Pair(1, 1)
        override fun reset() {}
    }
    PracticeScreen(
        viewModel = mockViewModel,
        onNavigateToResult = {},
        onNavigateToWordDetail = {},
        onBackClick = {}
    )
}
