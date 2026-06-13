package com.myproject.linmtrans.features.feature_home

import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import com.myproject.linmtrans.features.feature_splash.SplashScreen
import kotlinx.serialization.Serializable

@Serializable
object HomeRoute

fun NavGraphBuilder.homeScreen() {
    composable<HomeRoute>{
        HomeScreen()
    }
}

fun NavController.navigationToHome() {
    this.navigate(HomeRoute) {
        popUpTo(graph.startDestinationId) { saveState = true}
        launchSingleTop = true
        restoreState = true
    }
}