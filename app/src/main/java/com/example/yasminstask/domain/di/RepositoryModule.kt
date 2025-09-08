package com.example.yasminstask.domain.di

import com.example.yasminstask.data.remote.CharacterApi
import com.example.yasminstask.data.repository.CharactersRepoImpl
import com.example.yasminstask.domain.model.repository.CharacterRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
internal object RepositoryModule {
    @Provides
    @Singleton
    fun provideCertificatesRepository(
        apiService: CharacterApi,

    ): CharacterRepository {
        return CharactersRepoImpl(apiService)
    }
}