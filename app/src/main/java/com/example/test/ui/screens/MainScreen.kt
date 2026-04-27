package com.example.test.ui.screens

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import com.example.test.data.repository.LocalDataRepository
import com.example.test.data.repository.WordRepository
import com.example.test.navigation.AppNavigation
import com.example.test.ui.components.BottomNavigationBar
import com.example.test.ui.screens.ReviewScreen
import com.example.test.viewmodel.CategoryViewModel
import com.example.test.viewmodel.LearningViewModel
import com.example.test.viewmodel.PracticeViewModel
import com.example.test.viewmodel.ProfileViewModel
import com.example.test.viewmodel.SearchViewModel

@Composable
fun MainScreen() {
    // 使用 remember 保持导航状态
    val navigation = remember { AppNavigation() }
    val context = LocalContext.current
    val repository = remember { WordRepository(context) }
    val localDataRepository = remember { LocalDataRepository(context) }
    val practiceViewModel = remember { PracticeViewModel(repository, localDataRepository) }
    val searchViewModel = remember { SearchViewModel(repository) }
    val categoryViewModel = remember { CategoryViewModel(repository) }
    val profileViewModel = remember { ProfileViewModel(repository, localDataRepository) }
    val learningViewModel = remember { LearningViewModel() }

    Scaffold(
        modifier = Modifier
            .fillMaxSize()
            .systemBarsPadding(),
        bottomBar = {
            // 底部导航栏
            if (navigation.isBottomTabScreen(navigation.currentScreen)) {
                BottomNavigationBar(
                    navigation = navigation,
                    onTabClick = { screen -> navigation.navigateTo(screen) }
                )
            }
        }
    ) { paddingValues ->
        // 主内容区域
        Box(modifier = Modifier.padding(paddingValues)) {
            when (navigation.currentScreen) {
                is com.example.test.navigation.Screen.Home -> {
                    HomeScreen(navigation = navigation)
                }
                is com.example.test.navigation.Screen.Review -> {
                    ReviewScreen(
                        viewModel = profileViewModel,
                        onBackClick = { navigation.navigateBack() }
                    )
                }
                is com.example.test.navigation.Screen.Practice -> {
                    PracticeScreen(
                        viewModel = practiceViewModel,
                        onNavigateToResult = { navigation.navigateToResult() },
                        onNavigateToWordDetail = { wordId -> navigation.navigateToWordDetail(wordId) },
                        onNavigateBack = { navigation.navigateBack() }
                    )
                }
                is com.example.test.navigation.Screen.Search -> {
                    SearchScreen(
                        viewModel = searchViewModel,
                        onNavigateToWordDetail = { wordId -> navigation.navigateToWordDetail(wordId) }
                    )
                }
                is com.example.test.navigation.Screen.Category -> {
                    CategoryScreen(
                        viewModel = categoryViewModel,
                        onNavigateToWordDetail = { wordId -> navigation.navigateToWordDetail(wordId) }
                    )
                }
                is com.example.test.navigation.Screen.Profile -> {
                    ProfileScreen(
                        viewModel = profileViewModel,
                        onNavigateToFavorites = { navigation.navigateToFavorites() },
                        onNavigateToWrongBook = { navigation.navigateToWrongBook() },
                        onNavigateToSettings = { navigation.navigateToSettings() },
                        onNavigateToLearningAnalytics = { navigation.navigateToLearningAnalytics() }
                    )
                }
                is com.example.test.navigation.Screen.WordDetail -> {
                    val wordId = navigation.selectedWordId ?: 1
                    WordDetailScreen(
                        wordId = wordId,
                        viewModel = profileViewModel,
                        onBackClick = { navigation.navigateBack() }
                    )
                }
                is com.example.test.navigation.Screen.Result -> {
                    ResultScreen(
                        viewModel = practiceViewModel,
                        onRetryClick = { 
                            practiceViewModel.reset()
                            navigation.navigateTo(com.example.test.navigation.Screen.Practice)
                        },
                        onBackClick = { navigation.navigateTo(com.example.test.navigation.Screen.Practice) }
                    )
                }
                is com.example.test.navigation.Screen.Favorites -> {
                    FavoritesScreen(
                        viewModel = profileViewModel,
                        onNavigateToWordDetail = { wordId -> navigation.navigateToWordDetail(wordId) },
                        onBackClick = { navigation.navigateBack() }
                    )
                }
                is com.example.test.navigation.Screen.WrongBook -> {
                    WrongBookScreen(
                        viewModel = profileViewModel,
                        onBackClick = { navigation.navigateBack() }
                    )
                }
                is com.example.test.navigation.Screen.Settings -> {
                    SettingsScreen(
                        onBackClick = { navigation.navigateBack() }
                    )
                }
                is com.example.test.navigation.Screen.LearningAnalytics -> {
                    LearningAnalyticsScreen(
                        onNavigateBack = { navigation.navigateBack() },
                        viewModel = learningViewModel
                    )
                }
            }
        }
    }
}

@Preview
@Composable
fun MainScreenPreview() {
    MainScreen()
}
