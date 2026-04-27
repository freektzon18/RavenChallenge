package com.example.ravenchallenge.architecture.nav

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.ravenchallenge.architecture.data.routes.HackerNewsRoutes.HACKER_NEWS_LIST
import com.example.ravenchallenge.architecture.data.routes.HackerNewsRoutes.HACKER_NEWS_SPLASH_SCREEN
import com.example.ravenchallenge.architecture.data.routes.HackerNewsRoutes.HACKER_NEW_DETAIL
import com.example.ravenchallenge.architecture.presentation.detail.view.HackerNewDetailScreen
import com.example.ravenchallenge.architecture.presentation.list.view.NewListScreen
import com.example.ravenchallenge.architecture.presentation.splash.HackerNewsSplashScreen

@Composable
fun HackerNewsNavGraph() {
    val navController = rememberNavController()

    NavHost(
      navController = navController,
        startDestination = HACKER_NEWS_SPLASH_SCREEN,
        modifier = Modifier
    ){
        composable(HACKER_NEWS_SPLASH_SCREEN) {
            HackerNewsSplashScreen() {
                navController.navigate(HACKER_NEWS_LIST) {
                    popUpTo(HACKER_NEWS_SPLASH_SCREEN) { inclusive = true }
                }
            }
        }
        composable(HACKER_NEWS_LIST){
            NewListScreen(
                modifier = Modifier
            ) {
                navController.navigate(HACKER_NEW_DETAIL)
            }
        }
        composable(HACKER_NEW_DETAIL){
            HackerNewDetailScreen(
                onBackAction = {
                    navController.popBackStack()
                }
            )
        }
    }
}