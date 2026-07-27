package com.example.currex.data.database.mappers

import com.example.currex.data.database.models.CurrencyDetailsRelation
import com.example.currex.domain.Mapper
import com.example.currex.domain.models.CurrencyDetails
import javax.inject.Inject

class CurrencyDetailsDatabaseMapper @Inject constructor(
    private val currencyMapper: CurrencyDatabaseMapper,
    private val offerMapper: BankExchangeOfferDatabaseMapper
) : Mapper<CurrencyDetailsRelation, CurrencyDetails> {
    override fun domainToModel(domain: CurrencyDetails) = CurrencyDetailsRelation(
        currency = currencyMapper.domainToModel(domain.currency),
        banks = domain.banks.map(offerMapper::domainToModel)
    )

    override fun modelToDomain(model: CurrencyDetailsRelation) = CurrencyDetails(
        currency = currencyMapper.modelToDomain(model.currency),
        chart = emptyList(),
        banks = model.banks.map(offerMapper::modelToDomain)
    )
}

