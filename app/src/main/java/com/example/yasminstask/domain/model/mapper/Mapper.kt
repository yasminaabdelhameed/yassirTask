package com.example.yasminstask.domain.model.mapper

import com.example.yasminstask.data.remote.response.CharacterDto
import com.example.yasminstask.domain.model.Character
import com.example.yasminstask.domain.model.CharacterPage


fun CharacterDto.toDomainCharacterPage(): CharacterPage {
    return CharacterPage(
        info = CharacterPage.Info(
            count = info.count,
            pages = info.pages,
            next = info.next,
            prev = info.next
        ),
        characters = results.map { Character(it.id, it.name, it.image, it.species, it.status) }
    )
}
