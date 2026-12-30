package com.jykim.fanfeed.presentation

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.navigation.NavDestination
import androidx.navigation.NavDestination.Companion.hasRoute
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.jykim.fanfeed.presentation.favorites.FavoritesScreen
import com.jykim.fanfeed.presentation.home.HomeScreen
import com.jykim.fanfeed.presentation.navigation.FavoritesRoute
import com.jykim.fanfeed.presentation.navigation.HomeRoute
import com.jykim.fanfeed.presentation.navigation.SearchRoute
import com.jykim.fanfeed.presentation.navigation.TopLevelDestination
import com.jykim.fanfeed.presentation.search.SearchScreen

@Composable
fun FanFeedApp() {
    val navController = rememberNavController()
    val backStackEntry by navController.currentBackStackEntryAsState()

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        bottomBar = {
            FanFeedBottomBar(
                currentDestination = backStackEntry?.destination,
                onTabClick = navController::navigateToTab
            )
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = HomeRoute,
            modifier = Modifier.padding(innerPadding)
        ) {
            composable<HomeRoute> { HomeScreen() }
            composable<SearchRoute> { SearchScreen() }
            composable<FavoritesRoute> { FavoritesScreen() }
        }
    }
}

@Composable
private fun FanFeedBottomBar(
    currentDestination: NavDestination?,
    onTabClick: (TopLevelDestination) -> Unit
) {
    NavigationBar {
        TopLevelDestination.entries.forEach { tab ->
            NavigationBarItem(
                selected = currentDestination?.hasRoute(tab.route::class) == true,
                onClick = { onTabClick(tab) },
                icon = {
                    // 바로 아래 라벨이 같은 내용을 읽어 주므로 아이콘 설명은 비워 둔다
                    Icon(painter = painterResource(tab.iconRes), contentDescription = null)
                },
                label = { Text(text = stringResource(tab.labelRes)) }
            )
        }
    }
}

private fun NavHostController.navigateToTab(tab: TopLevelDestination) {
    navigate(tab.route) {
        // 탭을 옮길 때마다 화면이 쌓이지 않게 홈까지 비우고, 비운 탭의 상태는 저장해 둔다
        popUpTo(graph.findStartDestination().id) { saveState = true }
        launchSingleTop = true
        restoreState = true
    }
}
