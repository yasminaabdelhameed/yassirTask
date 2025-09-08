package com.example.yasminstask.domain.model.repository

import com.example.yasminstask.domain.model.Character
import com.example.yasminstask.domain.model.CharacterPage
import com.example.yasminstask.domain.model.Resource

interface CharacterRepository {
    suspend fun fetchCharacterPage(
        page: Int
    ): Resource<CharacterPage?>

    suspend fun fetchAllCharactersByName(searchQuery: String)
    fun getCharacterById(id: Int): Character?
}