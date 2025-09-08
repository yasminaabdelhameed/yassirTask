package com.example.yasminstask.domain.di

import android.app.Application
import android.content.Context
import android.content.SharedPreferences
import com.example.yasminstask.data.remote.CharacterApi
import com.example.yasminstask.data.remote.CharacterApi.Companion.BASE_URL
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import retrofit2.Retrofit
import retrofit2.converter.moshi.MoshiConverterFactory
import retrofit2.create
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
class AppModule {


    @Provides
    fun provideContext(application: Application): Context = application.applicationContext


    @Provides
    @Singleton
    fun provideBeerApi(): CharacterApi {
        return Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(MoshiConverterFactory.create())
            .build()
            .create()
    }

}