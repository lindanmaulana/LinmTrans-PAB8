package com.myproject.linmtrans.features.feature_splash

import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import com.myproject.linmtrans.features.feature_home.HomeRoute
import kotlinx.serialization.Serializable

@Serializable
object SplashRoute

fun NavGraphBuilder.splashScreen(
    onLetsGoClick: () -> Unit
) {
    composable<SplashRoute>{
        SplashScreen( onLetsGoClicked = onLetsGoClick )
    }
}