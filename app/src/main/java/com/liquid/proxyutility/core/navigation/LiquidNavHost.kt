package com.liquid.proxyutility.core.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.liquid.proxyutility.feature.home.presentation.HomeRoute

@Composable
fun LiquidNavHost(
    navController: NavHostController,
    modifier: Modifier = Modifier
) {
    NavHost(
        navController = navController,
        startDestination = LiquidDestination.Home.route,
        modifier = modifier
    ) {
        composable(LiquidDestination.Home.route) {
            HomeRoute()
        }
    }
}
