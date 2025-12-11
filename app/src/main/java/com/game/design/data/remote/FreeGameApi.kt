package com.game.design.data.remote

import com.game.design.data.remote.dto.FreeGameDto
import retrofit2.http.GET

interface FreeGameApi {
    @GET("games")
    suspend fun getFreeGame(): List<FreeGameDto>
}