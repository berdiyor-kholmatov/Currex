package com.example.currex.data.network.mappers

import com.example.currex.data.network.models.GoldDTO
import com.example.currex.domain.Mapper
import com.example.currex.domain.models.Gold
import javax.inject.Inject

class GoldDTOMapper @Inject constructor() : Mapper<GoldDTO, Gold> {
    override fun domainToModel(domain: Gold) = GoldDTO(
        buyBackDamaged = domain.buyBackDamaged, buyBackIntact = domain.buyBackIntact,
        id = domain.id, sellPrice = domain.sellPrice, sourceDate = domain.sourceDate,
        updatedAt = domain.updatedAt, weightGrams = domain.weightGrams
    )
    override fun modelToDomain(model: GoldDTO) = Gold(
        buyBackDamaged = model.buyBackDamaged, buyBackIntact = model.buyBackIntact,
        id = model.id, sellPrice = model.sellPrice, sourceDate = model.sourceDate,
        updatedAt = model.updatedAt, weightGrams = model.weightGrams
    )
}

