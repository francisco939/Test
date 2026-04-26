package com.example.test.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.BottomAppBar
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import com.example.test.navigation.AppNavigation
import com.example.test.navigation.Screen
import com.example.test.ui.theme.Green40

@Composable
fun BottomNavigationBar(
    navigation: AppNavigation,
    onTabClick: (Screen) -> Unit
) {
    BottomAppBar(
        modifier = Modifier.height(80.dp),
        containerColor = Color.White,
        contentColor = MaterialTheme.colorScheme.onSurface
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceAround,
            verticalAlignment = Alignment.CenterVertically
        ) {
            NavigationTab(
                screen = Screen.Home,
                iconRes = android.R.drawable.ic_menu_compass,
                label = "首页",
                isSelected = navigation.currentScreen == Screen.Home,
                onClick = { onTabClick(Screen.Home) }
            )
            NavigationTab(
                screen = Screen.Search,
                iconRes = android.R.drawable.ic_search_category_default,
                label = "词语搜索",
                isSelected = navigation.currentScreen == Screen.Search,
                onClick = { onTabClick(Screen.Search) }
            )
            // 中间的加号按钮
            Surface(
                modifier = Modifier
                    .size(56.dp)
                    .padding(bottom = 20.dp),
                shape = CircleShape,
                color = Green40
            ) {
                Icon(
                    painter = painterResource(id = android.R.drawable.ic_input_add),
                    contentDescription = "添加",
                    modifier = Modifier.size(32.dp),
                    tint = Color.White
                )
            }
            NavigationTab(
                screen = Screen.Category,
                iconRes = android.R.drawable.ic_menu_gallery,
                label = "词语分类",
                isSelected = navigation.currentScreen == Screen.Category,
                onClick = { onTabClick(Screen.Category) }
            )
            NavigationTab(
                screen = Screen.Profile,
                iconRes = android.R.drawable.ic_menu_myplaces,
                label = "我的",
                isSelected = navigation.currentScreen == Screen.Profile,
                onClick = { onTabClick(Screen.Profile) }
            )
        }
    }
}

@Composable
private fun NavigationTab(
    screen: Screen,
    iconRes: Int,
    label: String,
    isSelected: Boolean,
    onClick: () -> Unit
) {
    Column(
        modifier = Modifier
            .clickable { onClick() }
            .padding(12.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Icon(
            painter = painterResource(id = iconRes),
            contentDescription = label,
            modifier = Modifier.size(24.dp),
            tint = if (isSelected) Green40 else Color(0xFF9E9E9E)
        )
        Spacer(modifier = Modifier.height(4.dp))
        Text(
            text = label,
            fontSize = 12.sp,
            color = if (isSelected) Green40 else Color(0xFF9E9E9E)
        )
    }
}
