package com.example.yasminstask.data.repository

import android.app.PendingIntent.CanceledException
import android.util.Log
import com.example.yasminstask.data.remote.CharacterApi
import com.example.yasminstask.domain.model.CharacterPage
import com.example.yasminstask.domain.model.Resource
import com.example.yasminstask.domain.model.mapper.toDomainCharacterPage
import com.example.yasminstask.domain.model.repository.CharacterRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.async
import kotlinx.coroutines.withContext
import javax.inject.Inject
import com.example.yasminstask.domain.model.Character
import javax.inject.Singleton
import kotlin.coroutines.cancellation.CancellationException

@Singleton
class CharactersRepoImpl @Inject constructor(private val characterApi: CharacterApi) :
    CharacterRepository {
    private var cachedResult: List<Character>? = null
    override suspend fun fetchCharacterPage(
        page: Int,
    ): Resource<CharacterPage> {
        return withContext(Dispatchers.IO) {
            try {
                async {
                    characterApi.getCharacters(page).toDomainCharacterPage()
                }.await()
                    .let {
                        cachedResult = if (cachedResult == null) {
                            it.characters
                        } else {
                            addListWithoutDuplicates(cachedResult!!, it.characters)
                        }
                        Resource.success(it)
                    }
            } catch (e: Exception) {

                Resource.error(e.message ?: "Unknown Error")
            }
        }
    }

    override fun getCharacterById(id: Int): Character? {
        return cachedResult?.let { it ->
            it.find { it.id == id }
        }
    }

    override suspend fun fetchAllCharactersByName(searchQuery: String) {
        TODO("Not yet implemented")
    }

    fun <T> addListWithoutDuplicates(list1: List<T>, list2: List<T>): List<T> {
        val combinedSet = list1.toMutableSet() // Convert list1 to a mutable set
        combinedSet.addAll(list2) // Add all elements from list2
        return combinedSet.toList() // Convert back to a list
    }
//    suspend fun fetchAllCharactersByName(page Int ,searchQuery: String): CharacterPage {
//        return characterApi.getCharacter(pageNumber = page, queryParams = ["name":se
//        archQuery])
//    }
}