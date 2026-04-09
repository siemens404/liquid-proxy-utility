package com.liquid.proxyutility.data.repository

import com.liquid.proxyutility.domain.model.ProxyProfile
import com.liquid.proxyutility.domain.repository.ProxyRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOf
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class InMemoryProxyRepository @Inject constructor() : ProxyRepository {
    override fun observeProfiles(): Flow<List<ProxyProfile>> {
        return flowOf(
            listOf(
                ProxyProfile(
                    id = "sample-vless-1",
                    displayName = "Default VLESS",
                    protocol = "VLESS + REALITY",
                    endpointHost = "de-1.liquid.net",
                    endpointPort = 443,
                    isActive = true
                ),
                ProxyProfile(
                    id = "sample-trojan-1",
                    displayName = "Fallback Trojan",
                    protocol = "Trojan",
                    endpointHost = "sg-3.liquid.net",
                    endpointPort = 8443,
                    isActive = false
                )
            )
        )
    }
}
