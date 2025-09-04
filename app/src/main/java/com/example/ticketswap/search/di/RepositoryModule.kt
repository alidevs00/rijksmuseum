package com.example.ticketswap.search.di

import com.example.ticketswap.search.data.repository.CollectionRepositoryImpl
import com.example.ticketswap.search.domain.repository.CollectionRepository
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
    abstract fun bindChallengesRepository(impl: CollectionRepositoryImpl): CollectionRepository
}
