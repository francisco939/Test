package com.example.test.ui.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.foundation.clickable
import com.example.test.viewmodel.SearchViewModel
import com.example.test.ui.theme.Green40

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SearchScreen(
    viewModel: SearchViewModel,
    onNavigateToWordDetail: (Int) -> Unit
) {
    var searchText by remember { mutableStateOf(TextFieldValue("")) }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .fillMaxHeight()
            .padding(20.dp)
    ) {
        // 页面标题
        Text(
            text = "词语搜索",
            fontSize = 24.sp,
            fontWeight = androidx.compose.ui.text.font.FontWeight.Bold,
            color = Green40,
            modifier = Modifier.padding(bottom = 24.dp)
        )

        // 搜索输入框
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            OutlinedTextField(
                value = searchText,
                onValueChange = { 
                    searchText = it
                    viewModel.performSearch(it.text)
                },
                modifier = Modifier
                    .weight(1f)
                    .padding(bottom = 24.dp),
                placeholder = { Text(text = "搜索词语、成语", color = Color(0xFF66BB6A)) },
                leadingIcon = {
                    Icon(
                        painter = painterResource(id = android.R.drawable.ic_search_category_default),
                        contentDescription = "搜索",
                        tint = Color(0xFF66BB6A)
                    )
                },
                trailingIcon = {
                    if (searchText.text.isNotEmpty()) {
                        IconButton(onClick = {
                            searchText = TextFieldValue("")
                            viewModel.clearSearch()
                        }) {
                            Icon(
                                painter = painterResource(id = android.R.drawable.ic_menu_close_clear_cancel),
                                contentDescription = "清除",
                                tint = Color(0xFF66BB6A)
                            )
                        }
                    }
                },
                keyboardOptions = KeyboardOptions(imeAction = ImeAction.Search),
                keyboardActions = KeyboardActions(
                    onSearch = { viewModel.performSearch(searchText.text) }
                ),
                shape = RoundedCornerShape(28.dp),
                colors = TextFieldDefaults.colors(
                    focusedContainerColor = Color(0xFFF1F8E9),
                    unfocusedContainerColor = Color(0xFFF1F8E9),
                    focusedIndicatorColor = Green40,
                    unfocusedIndicatorColor = Color(0xFFE8F5E8)
                )
            )
        }

        // 最近搜索
        if (viewModel.getSearchKeyword().isEmpty()) {
            Column(modifier = Modifier.padding(bottom = 24.dp)) {
                Text(
                    text = "最近搜索",
                    fontSize = 18.sp,
                    fontWeight = androidx.compose.ui.text.font.FontWeight.Bold,
                    color = Green40,
                    modifier = Modifier.padding(bottom = 16.dp)
                )
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = androidx.compose.foundation.layout.Arrangement.Start,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    viewModel.getRecentSearches().forEach { word ->
                        Card(
                            modifier = Modifier
                                .padding(horizontal = 8.dp, vertical = 4.dp)
                                .clickable { 
                                    searchText = TextFieldValue(word)
                                    viewModel.performSearch(word)
                                },
                            shape = RoundedCornerShape(24.dp),
                            colors = CardDefaults.cardColors(
                                containerColor = Color.White
                            ),
                            elevation = CardDefaults.cardElevation(2.dp)
                        ) {
                            Text(
                                text = word,
                                fontSize = 14.sp,
                                color = Color(0xFF2E7D32),
                                modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
                            )
                        }
                    }
                }
            }

            // 热门推荐
            Column(modifier = Modifier.padding(bottom = 24.dp)) {
                Text(
                    text = "热门推荐",
                    fontSize = 18.sp,
                    fontWeight = androidx.compose.ui.text.font.FontWeight.Bold,
                    color = Green40,
                    modifier = Modifier.padding(bottom = 16.dp)
                )
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = androidx.compose.foundation.layout.Arrangement.Start,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    viewModel.getHotWords().forEach { word ->
                        Card(
                            modifier = Modifier
                                .padding(horizontal = 8.dp, vertical = 4.dp)
                                .clickable { 
                                    // 简化实现，直接使用已知的词语ID
                                    val wordId = when (word) {
                                        "静谧" -> 3
                                        "一心一意" -> 1
                                        "兴高采烈" -> 2
                                        "和蔼" -> 4
                                        else -> 1
                                    }
                                    onNavigateToWordDetail(wordId)
                                },
                            shape = RoundedCornerShape(24.dp),
                            colors = CardDefaults.cardColors(
                                containerColor = Color(0xFFE8F5E8)
                            ),
                            elevation = CardDefaults.cardElevation(2.dp)
                        ) {
                            Text(
                                text = word,
                                fontSize = 14.sp,
                                color = Green40,
                                modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
                            )
                        }
                    }
                }
            }
        }

        // 搜索结果
        val searchResults = viewModel.getSearchResults()
        if (searchResults.isNotEmpty()) {
            Text(
                text = "搜索结果",
                fontSize = 18.sp,
                fontWeight = androidx.compose.ui.text.font.FontWeight.Bold,
                color = Green40,
                modifier = Modifier.padding(bottom = 16.dp)
            )
            searchResults.forEach { word ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 12.dp)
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
                            .padding(20.dp)
                    ) {
                        Text(
                            text = word.name,
                            fontSize = 18.sp,
                            fontWeight = androidx.compose.ui.text.font.FontWeight.SemiBold,
                            color = Green40,
                            modifier = Modifier.padding(bottom = 8.dp)
                        )
                        Text(
                            text = word.definition,
                            fontSize = 14.sp,
                            color = Color(0xFF66BB6A),
                            lineHeight = 18.sp
                        )
                    }
                }
            }
        } else if (viewModel.getSearchKeyword().isNotEmpty()) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(48.dp, 20.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = androidx.compose.foundation.layout.Arrangement.Center
            ) {
                Text(
                    text = "暂无相关词语，请尝试其他关键词",
                    fontSize = 16.sp,
                    color = Color(0xFF66BB6A),
                    textAlign = androidx.compose.ui.text.style.TextAlign.Center
                )
            }
        }
    }
}
