package com.example.test.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.test.data.model.LearningCurvePoint
import com.example.test.ui.theme.Green40

@Composable
fun LearningCurveChart(
    data: List<LearningCurvePoint>,
    modifier: Modifier = Modifier
) {
    if (data.isEmpty()) {
        EmptyState(message = "暂无学习数据")
        return
    }

    val maxValue = data.maxOfOrNull { it.value }?.coerceAtLeast(100f) ?: 100f
    val minValue = data.minOfOrNull { it.value }?.coerceAtMost(0f) ?: 0f
    val valueRange = maxValue - minValue

    Box(modifier = modifier) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            val padding = 50.dp.toPx()
            val chartWidth = size.width - padding * 2
            val chartHeight = size.height - padding * 2

            // 绘制X轴
            drawLine(
                color = Color.Gray,
                start = Offset(padding, size.height - padding),
                end = Offset(size.width - padding, size.height - padding),
                strokeWidth = 2.dp.toPx()
            )

            // 绘制Y轴
            drawLine(
                color = Color.Gray,
                start = Offset(padding, padding),
                end = Offset(padding, size.height - padding),
                strokeWidth = 2.dp.toPx()
            )

            // 绘制数据点和连线
            if (data.size > 1) {
                val path = Path()
                data.forEachIndexed { index, point ->
                    val x = padding + (index.toFloat() / (data.size - 1)) * chartWidth
                    val y = size.height - padding - ((point.value - minValue) / valueRange) * chartHeight

                    if (index == 0) {
                        path.moveTo(x, y)
                    } else {
                        path.lineTo(x, y)
                    }

                    // 绘制数据点
                    drawCircle(
                        color = Green40,
                        radius = 6.dp.toPx(),
                        center = Offset(x, y)
                    )
                }

                drawPath(
                    path = path,
                    color = Green40,
                    style = Stroke(width = 3.dp.toPx())
                )
            }
        }

        // 绘制X轴标签
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .align(Alignment.BottomCenter)
                .padding(start = 50.dp, end = 50.dp, bottom = 10.dp),
            horizontalArrangement = androidx.compose.foundation.layout.Arrangement.SpaceBetween
        ) {
            data.forEach { point ->
                Text(
                    text = point.date,
                    fontSize = 10.sp,
                    color = Color.Gray
                )
            }
        }
    }
}

@Composable
fun EmptyState(message: String) {
    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        Text(
            text = message,
            fontSize = 16.sp,
            color = Color.Gray,
            fontWeight = FontWeight.Medium
        )
    }
}
