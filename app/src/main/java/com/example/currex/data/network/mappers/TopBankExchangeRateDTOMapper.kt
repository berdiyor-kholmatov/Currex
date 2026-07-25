package com.example.currex.data.network.mappers

import com.example.currex.data.network.models.TopBankExchangeRateDTO
import com.example.currex.domain.Mapper
import com.example.currex.domain.models.TopBankExchangeRate
import javax.inject.Inject

class TopBankExchangeRateDTOMapper @Inject constructor(
    private val offerMapper: BankExchangeOfferDTOMapper
) : Mapper<TopBankExchangeRateDTO, TopBankExchangeRate> {
    override fun domainToModel(domain: TopBankExchangeRate) = TopBankExchangeRateDTO(
        currency = domain.currency, nameUz = domain.nameUz, nameRu = domain.nameRu,
        nameEn = domain.nameEn, flagUrl = domain.flagUrl,
        bestBuy = offerMapper.domainToModel(domain.bestBuy),
        bestSell = offerMapper.domainToModel(domain.bestSell)
    )
    override fun modelToDomain(model: TopBankExchangeRateDTO) = TopBankExchangeRate(
        currency = model.currency, nameUz = model.nameUz, nameRu = model.nameRu,
        nameEn = model.nameEn, flagUrl = model.flagUrl,
        bestBuy = offerMapper.modelToDomain(model.bestBuy),
        bestSell = offerMapper.modelToDomain(model.bestSell)
    )
}

