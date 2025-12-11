package com.game.design.data.remote.mapper

import com.game.design.data.remote.dto.FreeGameDto
import com.game.design.domain.model.FreeGames

fun FreeGameDto.toDomainFreeGames(): FreeGames {
    return FreeGames(gameUrl, id, shortDescription, thumbnail, title)
}