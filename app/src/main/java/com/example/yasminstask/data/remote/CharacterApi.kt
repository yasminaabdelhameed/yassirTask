package com.example.yasminstask.data.remote

import com.example.yasminstask.data.remote.response.CharacterDto
import retrofit2.http.GET
import retrofit2.http.Query

interface CharacterApi {

    @GET("character")
    suspend fun getCharacters(
        @Query("page") page: Int
    ): CharacterDto


    @GET("character")
    suspend fun getCharactersByName(
        @Query("page") page: Int,
    ): CharacterDto

    companion object {
        const val BASE_URL = "https://rickandmortyapi.com/api/"
    }
}