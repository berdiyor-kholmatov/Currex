package com.example.currex.data.network.mappers

import com.example.currex.data.network.models.CurrencyDetailsDTO
import com.example.currex.domain.Mapper
import com.example.currex.domain.models.CurrencyDetails
import javax.inject.Inject

class CurrencyDetailsDTOMapper @Inject constructor(
    private val currencyMapper: CurrencyDTOMapper,
    private val pointMapper: CurrencyChartPointDTOMapper,
    private val offerMapper: BankExchangeOfferDTOMapper
) : Mapper<CurrencyDetailsDTO, CurrencyDetails> {
    override fun domainToModel(domain: CurrencyDetails) = CurrencyDetailsDTO(
        currency = currencyMapper.domainToModel(domain.currency),
        chart = domain.chart.map(pointMapper::domainToModel),
        banks = domain.banks.map(offerMapper::domainToModel)
    )
    override fun modelToDomain(model: CurrencyDetailsDTO) = CurrencyDetails(
        currency = currencyMapper.modelToDomain(model.currency),
        chart = model.chart.map(pointMapper::modelToDomain),
        banks = model.banks.map(offerMapper::modelToDomain)
    )
}

