package com.liquid.proxyutility.domain.usecase

import com.liquid.proxyutility.domain.model.ProxyProfile
import com.liquid.proxyutility.domain.repository.ProxyRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class ObserveProfilesUseCase @Inject constructor(
    private val proxyRepository: ProxyRepository
) {
    operator fun invoke(): Flow<List<ProxyProfile>> = proxyRepository.observeProfiles()
}
