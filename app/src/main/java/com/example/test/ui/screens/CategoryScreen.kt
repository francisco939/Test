package com.example.test.ui.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.foundation.clickable
import androidx.compose.foundation.lazy.grid.items
import com.example.test.viewmodel.CategoryViewModel
import com.example.test.ui.theme.Green40

@Composable
fun CategoryScreen(
    viewModel: CategoryViewModel,
    onNavigateToWordDetail: (Int) -> Unit
) {
    var selectedCategory by remember { mutableStateOf(viewModel.getCategories().first()) }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .fillMaxHeight()
            .padding(20.dp)
    ) {
        // 页面标题
        Text(
            text = "词语分类",
            fontSize = 24.sp,
            fontWeight = androidx.compose.ui.text.font.FontWeight.Bold,
            color = Green40,
            modifier = Modifier.padding(bottom = 24.dp)
        )

        // 搜索栏
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 24.dp),
            shape = RoundedCornerShape(28.dp),
            colors = CardDefaults.cardColors(
                containerColor = Color(0xFFF1F8E9)
            ),
            elevation = CardDefaults.cardElevation(2.dp)
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                verticalAlignment = androidx.compose.ui.Alignment.CenterVertically
            ) {
                Icon(
                    painter = painterResource(id = android.R.drawable.ic_search_category_default),
                    contentDescription = "搜索",
                    modifier = Modifier.size(20.dp),
                    tint = Color(0xFF66BB6A)
                )
                Spacer(modifier = Modifier.width(12.dp))
                Text(
                    text = "搜索词语",
                    fontSize = 16.sp,
                    color = Color(0xFF66BB6A)
                )
            }
        }

        // 分类标签网格
        val categories = viewModel.getCategories()
        val categoryColors = listOf(
            Color(0xFF4CAF50), // 绿色
            Color(0xFFFF9800), // 橙色
            Color(0xFF2196F3), // 蓝色
            Color(0xFF9C27B0), // 紫色
            Color(0xFFF44336), // 红色
            Color(0xFF00BCD4), // 青色
            Color(0xFF795548)  // 棕色
        )

        LazyVerticalGrid(
            columns = GridCells.Fixed(3),
            modifier = Modifier
                .fillMaxWidth()
                .height(180.dp),
            horizontalArrangement = androidx.compose.foundation.layout.Arrangement.spacedBy(16.dp),
            verticalArrangement = androidx.compose.foundation.layout.Arrangement.spacedBy(16.dp)
        ) {
            items(categories) {
                val index = categories.indexOf(it)
                val isSelected = it == selectedCategory
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { 
                            selectedCategory = it
                            viewModel.setSelectedCategory(it)
                        },
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = if (isSelected) categoryColors[index % categoryColors.size] else Color.White
                    ),
                    elevation = CardDefaults.cardElevation(4.dp)
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center
                    ) {
                        Text(
                            text = it,
                            fontSize = 16.sp,
                            fontWeight = androidx.compose.ui.text.font.FontWeight.SemiBold,
                            color = if (isSelected) Color.White else Color(0xFF2E7D32)
                        )
                    }
                }
            }
        }

        // 词语网格
        val words = viewModel.getWordsByCategory(selectedCategory)
        Spacer(modifier = Modifier.height(32.dp))
        Text(
            text = "相关词语",
            fontSize = 18.sp,
            fontWeight = androidx.compose.ui.text.font.FontWeight.Bold,
            color = Green40,
            modifier = Modifier.padding(bottom = 16.dp)
        )
        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = androidx.compose.foundation.layout.Arrangement.spacedBy(16.dp),
            verticalArrangement = androidx.compose.foundation.layout.Arrangement.spacedBy(16.dp)
        ) {
            items(words.size) {
                val word = words[it]
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { onNavigateToWordDetail(word.id) },
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = Color.White
                    ),
                    elevation = CardDefaults.cardElevation(4.dp)
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(20.dp, 16.dp)
                    ) {
                        Text(
                            text = word.name,
                            fontSize = 18.sp,
                            fontWeight = androidx.compose.ui.text.font.FontWeight.SemiBold,
                            color = Green40,
                            modifier = Modifier.padding(bottom = 8.dp)
                        )
                        Text(
                            text = word.definition.take(20),
                            fontSize = 14.sp,
                            color = Color(0xFF66BB6A),
                            lineHeight = 18.sp
                        )
                    }
                }
            }
        }
    }
}
