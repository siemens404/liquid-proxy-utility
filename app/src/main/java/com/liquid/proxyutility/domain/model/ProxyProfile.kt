package com.liquid.proxyutility.domain.model

data class ProxyProfile(
    val id: String,
    val displayName: String,
    val protocol: String,
    val endpointHost: String,
    val endpointPort: Int,
    val isActive: Boolean
)
