package com.liquid.proxyutility.domain.repository

import com.liquid.proxyutility.domain.model.ProxyProfile
import kotlinx.coroutines.flow.Flow

interface ProxyRepository {
    fun observeProfiles(): Flow<List<ProxyProfile>>
}
