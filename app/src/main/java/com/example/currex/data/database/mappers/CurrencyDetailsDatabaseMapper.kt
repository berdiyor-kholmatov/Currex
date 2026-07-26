package com.example.currex.data.database.mappers

import com.example.currex.data.database.models.CurrencyDetailsEntity
import com.example.currex.domain.Mapper
import com.example.currex.domain.models.CurrencyDetails

class CurrencyDetailsDatabaseMapper(
    private val currencyMapper: CurrencyDatabaseMapper,
    private val pointMapper: CurrencyChartPointDatabaseMapper,
    private val offerMapper: BankExchangeOfferDatabaseMapper
) : Mapper<CurrencyDetailsEntity, CurrencyDetails> {
    override fun domainToModel(domain: CurrencyDetails) = CurrencyDetailsEntity(
        currencyId = domain.currency.currency,
        currency = currencyMapper.domainToModel(domain.currency),
        chart = domain.chart.map(pointMapper::domainToModel),
        banks = domain.banks.map(offerMapper::domainToModel)
    )
    override fun modelToDomain(model: CurrencyDetailsEntity) = CurrencyDetails(
        currency = currencyMapper.modelToDomain(model.currency),
        chart = model.chart.map(pointMapper::modelToDomain),
        banks = model.banks.map(offerMapper::modelToDomain)
    )
}

