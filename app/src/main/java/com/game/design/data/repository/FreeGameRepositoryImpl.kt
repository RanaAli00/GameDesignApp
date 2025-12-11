package com.game.design.data.repository

import com.game.design.core.common.Resource
import com.game.design.data.remote.FreeGameApi
import com.game.design.data.remote.mapper.toDomainFreeGames
import com.game.design.domain.model.FreeGames
import com.game.design.domain.repository.FreeGamesRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOn

class FreeGameRepositoryImpl(private val freeGameApi: FreeGameApi) : FreeGamesRepository {
    override fun getFreeGames(): Flow<Resource<List<FreeGames>>> = flow {
        emit(Resource.Loading())
        try {
            val result = freeGameApi.getFreeGame().map {
                it.toDomainFreeGames()
            }
            emit(Resource.Success(result))

        } catch (ex: Exception) {
            emit(Resource.Error(ex.message.toString()))
        }
    }.flowOn(Dispatchers.IO)
        .catch {     emit(Resource.Error(it.message.toString())) }
}