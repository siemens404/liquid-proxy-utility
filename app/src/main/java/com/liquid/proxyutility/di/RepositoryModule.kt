package com.liquid.proxyutility.di

import com.liquid.proxyutility.data.repository.InMemoryProxyRepository
import com.liquid.proxyutility.domain.repository.ProxyRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {
    @Binds
    @Singleton
    abstract fun bindProxyRepository(
        impl: InMemoryProxyRepository
    ): ProxyRepository
}
