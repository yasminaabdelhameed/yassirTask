package com.example.yasminstask.presentation.home.detailes


import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.yasminstask.domain.model.Character
import com.example.yasminstask.presentation.home.CharacterViewModel
import com.example.yasminstask.ui.CharacterImage

sealed interface CharacterDetailsViewState {
    object Loading : CharacterDetailsViewState
    data class Error(val message: String) : CharacterDetailsViewState
    data class Success(
        val character: Character
    ) : CharacterDetailsViewState
}

@Composable
fun CharacterDetailsScreen(
    characterId: Int?,
    viewModel: CharacterViewModel = hiltViewModel(),
    onBackClicked: () -> Unit
) {

    val viewState by viewModel.detailesViewState.collectAsState()

    LaunchedEffect(key1 = Unit, block = {
        viewModel.fetchCharacter(characterId)
    })


    if (viewState != null) {

        Column {

            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(all = 16.dp)
            ) {


                item {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier
                            .border(
                                width = 1.dp,
                                color = viewState?.status?.asColor() ?: Color.Gray,
                                shape = RoundedCornerShape(12.dp)
                            )
                            .padding(horizontal = 12.dp, vertical = 4.dp)
                    ) {
                        Text(
                            text = viewState?.name ?: "",
                            fontSize = 20.sp,
                            color = Color.Black
                        )

                    }
                }
                item {
                    Text(
                        text = viewState?.Species ?: "",
                        fontSize = 20.sp,
                        color = Color.Black
                    )
                }
                item { Spacer(modifier = Modifier.height(8.dp)) }

                // Image
                item {
                    viewState?.let { CharacterImage(imageUrl = it.image) }
                }


            }
        }
    }
}

// Utility function
fun String.asColor(): Color {
    return when (this.lowercase()) {
        "alive" -> Color.Green
        "dead" -> Color.Red
        else -> Color.Gray
    }
}
