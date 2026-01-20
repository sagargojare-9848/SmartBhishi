package com.sbg.smartbhishi

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.rememberNavController
import com.sbg.feature_auth.navigation.authNavGraph
import com.sbg.feature_auth.navigation.bhishiNavGraph
import com.sbg.smartbhishi.ui.NavigationRoutes.Routes

@Composable
fun MainNavHost() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Routes.PRE_LOGIN
    ) {
        authNavGraph(navController)
        bhishiNavGraph(navController)
    }
}


