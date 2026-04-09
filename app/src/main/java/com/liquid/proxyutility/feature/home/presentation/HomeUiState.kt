package com.liquid.proxyutility.feature.home.presentation

import com.liquid.proxyutility.domain.model.ProxyProfile

data class HomeUiState(
    val isLoading: Boolean = false,
    val profiles: List<ProxyProfile> = emptyList()
)
