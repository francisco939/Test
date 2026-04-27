package com.example.test.navigation

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue

sealed class Screen {
    object Home : Screen()
    object Practice : Screen()
    object Search : Screen()
    object Category : Screen()
    object Profile : Screen()
    object WordDetail : Screen()
    object Result : Screen()
    object Favorites : Screen()
    object WrongBook : Screen()
    object Review : Screen()
    object Settings : Screen()
    object LearningAnalytics : Screen()
}

class AppNavigation {
    var currentScreen by mutableStateOf<Screen>(Screen.Home)
    var previousScreen by mutableStateOf<Screen>(Screen.Home)
    var selectedWordId by mutableStateOf<Int?>(null)

    fun navigateTo(screen: Screen) {
        previousScreen = currentScreen
        currentScreen = screen
    }

    fun navigateBack() {
        currentScreen = previousScreen
    }

    fun navigateToWordDetail(wordId: Int) {
        selectedWordId = wordId
        navigateTo(Screen.WordDetail)
    }

    fun navigateToResult() {
        navigateTo(Screen.Result)
    }

    fun navigateToFavorites() {
        navigateTo(Screen.Favorites)
    }

    fun navigateToWrongBook() {
        navigateTo(Screen.WrongBook)
    }

    fun navigateToSettings() {
        navigateTo(Screen.Settings)
    }

    fun navigateToReview() {
        navigateTo(Screen.Review)
    }

    fun navigateToLearningAnalytics() {
        navigateTo(Screen.LearningAnalytics)
    }

    fun getBottomTabScreens(): List<Screen> {
        return listOf(Screen.Home, Screen.Search, Screen.Category, Screen.Profile)
    }

    fun isBottomTabScreen(screen: Screen): Boolean {
        return getBottomTabScreens().contains(screen)
    }
}