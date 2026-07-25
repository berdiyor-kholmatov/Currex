package com.example.currex.data.database.mappers

import com.example.currex.data.database.models.TopBankExchangeRateEntity
import com.example.currex.domain.Mapper
import com.example.currex.domain.models.TopBankExchangeRate

class TopBankExchangeRateDatabaseMapper(
    private val offerMapper: BankExchangeOfferDatabaseMapper
) : Mapper<TopBankExchangeRateEntity, TopBankExchangeRate> {
    override fun domainToModel(domain: TopBankExchangeRate) = TopBankExchangeRateEntity(
        currency = domain.currency, nameUz = domain.nameUz, nameRu = domain.nameRu,
        nameEn = domain.nameEn, flagUrl = domain.flagUrl,
        bestBuy = offerMapper.domainToModel(domain.bestBuy), bestSell = offerMapper.domainToModel(domain.bestSell)
    )
    override fun modelToDomain(model: TopBankExchangeRateEntity) = TopBankExchangeRate(
        currency = model.currency, nameUz = model.nameUz, nameRu = model.nameRu,
        nameEn = model.nameEn, flagUrl = model.flagUrl,
        bestBuy = offerMapper.modelToDomain(model.bestBuy), bestSell = offerMapper.modelToDomain(model.bestSell)
    )
}

