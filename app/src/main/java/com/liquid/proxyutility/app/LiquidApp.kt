package com.liquid.proxyutility.app

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.compose.rememberNavController
import com.liquid.proxyutility.core.navigation.LiquidNavHost

@Composable
fun LiquidApp(modifier: Modifier = Modifier) {
    val navController = rememberNavController()

    LiquidNavHost(
        navController = navController,
        modifier = modifier
    )
}
