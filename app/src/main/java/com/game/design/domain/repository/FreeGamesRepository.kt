package com.game.design.domain.repository

import com.game.design.core.common.Resource
import com.game.design.data.remote.dto.FreeGameDto
import com.game.design.domain.model.FreeGames
import kotlinx.coroutines.flow.Flow

interface FreeGamesRepository {
    fun getFreeGames(): Flow<Resource<List<FreeGames>>>
}