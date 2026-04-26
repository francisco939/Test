package com.example.test.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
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
import com.example.test.viewmodel.ProfileViewModel

@Composable
fun WordDetailScreen(
    wordId: Int,
    viewModel: ProfileViewModel,
    onBackClick: () -> Unit
) {
    val word = viewModel.getWordById(wordId)
    val isFavoriteFlow = viewModel.isFavorite(wordId)
    val isFavorite = isFavoriteFlow?.collectAsState(initial = false)?.value ?: false
    var favoriteState by remember { mutableStateOf(isFavorite) }

    if (word == null) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(20.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(text = "词语不存在")
        }
        return
    }

    val scrollState = rememberScrollState()

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(20.dp)
            .verticalScroll(scrollState)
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
                text = "词语详情",
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF1F2937)
            )
            IconButton(onClick = {
                viewModel.toggleFavorite(wordId, word.name, word.pinyin)
                favoriteState = !favoriteState
            }) {
                Icon(
                    painter = painterResource(
                        id = if (favoriteState) android.R.drawable.btn_star_big_on else android.R.drawable.btn_star_big_off
                    ),
                    contentDescription = if (favoriteState) "取消收藏" else "收藏",
                    tint = if (favoriteState) Color(0xFF4A7BFF) else Color(0xFF6B7280)
                )
            }
        }

        // 词语和拼音
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = word.name,
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF1F2937),
                modifier = Modifier.padding(bottom = 6.dp)
            )
            Text(
                text = word.pinyin,
                fontSize = 15.sp,
                color = Color(0xFF6B7280)
            )
        }

        // 词性标签
        Card(
            modifier = Modifier
                .padding(bottom = 16.dp),
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(
                containerColor = Color(0xFFF0F4FF)
            ),

        ) {
            Text(
                text = word.pos,
                fontSize = 13.sp,
                color = Color(0xFF4A7BFF),
                modifier = Modifier.padding(horizontal = 14.dp, vertical = 6.dp)
            )
        }

        // 释义
        Column(modifier = Modifier.padding(bottom = 16.dp)) {
            Text(
                text = "释义：",
                fontSize = 15.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF1F2937),
                modifier = Modifier.padding(bottom = 4.dp)
            )
            Text(
                text = word.definition,
                fontSize = 15.sp,
                color = Color(0xFF1F2937)
            )
        }

        // 近义词
        Column(modifier = Modifier.padding(bottom = 16.dp)) {
            Text(
                text = "近义词：",
                fontSize = 15.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF1F2937),
                modifier = Modifier.padding(bottom = 4.dp)
            )
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = androidx.compose.foundation.layout.Arrangement.Start
            ) {
                word.synonyms.forEach { synonym ->
                    Card(
                        modifier = Modifier
                            .padding(horizontal = 4.dp, vertical = 4.dp),
                        shape = RoundedCornerShape(20.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = Color.White
                        ),

                    ) {
                        Text(
                            text = synonym,
                            fontSize = 13.sp,
                            color = Color(0xFF1F2937),
                            modifier = Modifier.padding(horizontal = 14.dp, vertical = 6.dp)
                        )
                    }
                }
            }
        }

        // 反义词
        Column(modifier = Modifier.padding(bottom = 16.dp)) {
            Text(
                text = "反义词：",
                fontSize = 15.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF1F2937),
                modifier = Modifier.padding(bottom = 4.dp)
            )
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = androidx.compose.foundation.layout.Arrangement.Start
            ) {
                word.antonyms.forEach { antonym ->
                    Card(
                        modifier = Modifier
                            .padding(horizontal = 4.dp, vertical = 4.dp),
                        shape = RoundedCornerShape(20.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = Color.White
                        ),

                    ) {
                        Text(
                            text = antonym,
                            fontSize = 13.sp,
                            color = Color(0xFF1F2937),
                            modifier = Modifier.padding(horizontal = 14.dp, vertical = 6.dp)
                        )
                    }
                }
            }
        }

        // 例句
        Column(modifier = Modifier.padding(bottom = 16.dp)) {
            Text(
                text = "例句：",
                fontSize = 15.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF1F2937),
                modifier = Modifier.padding(bottom = 4.dp)
            )
            word.examples.forEachIndexed { index, example ->
                Text(
                    text = "${index + 1}. $example",
                    fontSize = 15.sp,
                    color = Color(0xFF1F2937),
                    modifier = Modifier.padding(bottom = 4.dp)
                )
            }
        }
    }
}
