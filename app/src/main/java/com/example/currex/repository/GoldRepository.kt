package com.example.currex.repository

import com.example.currex.data.network.NetworkSource
import com.example.currex.data.network.mappers.GoldDTOMapper
import com.example.currex.domain.models.Gold
import javax.inject.Inject

class GoldRepository @Inject constructor(
    private val networkSource: NetworkSource,
    private val goldMapper: GoldDTOMapper
) : GoldRepositoryInterface {

    override suspend fun getGoldInfo(): List<Gold> {
        return networkSource.getGoldInfo()
            .map(goldMapper::modelToDomain)
    }
}
