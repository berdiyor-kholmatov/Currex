package com.example.currex.data.network.mappers

import com.example.currex.data.network.models.CurrencyChartDTO
import com.example.currex.domain.Mapper
import com.example.currex.domain.models.CurrencyChart
import javax.inject.Inject

class CurrencyChartDTOMapper @Inject constructor(
    private val pointMapper: CurrencyChartPointDTOMapper
) : Mapper<CurrencyChartDTO, CurrencyChart> {
    override fun domainToModel(domain: CurrencyChart) = CurrencyChartDTO(
        currency = domain.currency,
        range = domain.range,
        points = domain.points.map(pointMapper::domainToModel)
    )
    override fun modelToDomain(model: CurrencyChartDTO) = CurrencyChart(
        currency = model.currency,
        range = model.range,
        points = model.points.map(pointMapper::modelToDomain)
    )
}

