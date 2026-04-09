package com.liquid.proxyutility.core.navigation

sealed interface LiquidDestination {
    val route: String

    data object Home : LiquidDestination {
        override val route: String = "home"
    }
}
