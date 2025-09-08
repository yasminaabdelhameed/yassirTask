package com.example.yasminstask.presentation.home

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.yasminstask.domain.model.Character
import com.example.yasminstask.domain.model.CharacterPage
import com.example.yasminstask.domain.model.repository.CharacterRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class CharacterViewModel @Inject constructor(
    private val characterRepository: CharacterRepository
) : ViewModel() {
    private val _errorMessages = MutableSharedFlow<String>()
    val errorMessages: SharedFlow<String> = _errorMessages

    private val _viewState =
        MutableStateFlow<CharacterScreenViewState>(CharacterScreenViewState.Loading)
    val viewState: StateFlow<CharacterScreenViewState> = _viewState.asStateFlow()
    private val _viewDetailesState =
        MutableStateFlow<Character?>(null)

    val detailesViewState: StateFlow<Character?> = _viewDetailesState.asStateFlow()
    private val fetchedCharacterPages = mutableListOf<CharacterPage>()

    fun fetchInitialPage() = viewModelScope.launch {
        if (fetchedCharacterPages.isNotEmpty()) return@launch

        val initialPage = characterRepository.fetchCharacterPage(page = 1)
        initialPage.onSuccess { characterPage ->
            fetchedCharacterPages.clear()
            fetchedCharacterPages.add(characterPage!!)

            _viewState.update {
                return@update CharacterScreenViewState.GridDisplay(characters = characterPage.characters)
            }
        }.onError {
            Log.e("CharactersRepoImpl", "at on error of fetchInitialPage")
            // todo

            _errorMessages.tryEmit("Failed to fetch initial page")

        }.onLoading {

        }
    }


    fun fetchNextPage() = viewModelScope.launch {
        val nextPageIndex = fetchedCharacterPages.size + 1
        characterRepository.fetchCharacterPage(page = nextPageIndex).onSuccess { characterPage ->
            fetchedCharacterPages.add(characterPage!!)
            _viewState.update { currentState ->
                val currentCharacters =
                    (currentState as? CharacterScreenViewState.GridDisplay)?.characters
                        ?: emptyList()
                return@update CharacterScreenViewState.GridDisplay(characters = currentCharacters + characterPage.characters)
            }
        }.onError {
            Log.e("CharactersRepoImpl", "at on error of fetchInitialPage")

            _errorMessages.tryEmit("Failed to fetch next page")

        }.onLoading { }
    }

    fun fetchCharacter(characterId: Int?) {
        var res = characterId?.let { characterRepository.getCharacterById(it) }
        if (res != null)
            _viewDetailesState.update {
                res
            } else {

            _errorMessages.tryEmit("Character not found")

        }
    }

    fun filterText(filterdStr: String) {
        var char = fetchedCharacterPages.flatMap { it.characters }
        // If input is empty, show all items; otherwise, filter based on input
        _viewState.update {
            return@update CharacterScreenViewState.GridDisplay(characters = if (filterdStr.isBlank()) {
                char
            } else {
                char.filter { character: Character ->
                    character.name.contains(
                        filterdStr,
                        true
                    )
                }
            })
        }


    }
}