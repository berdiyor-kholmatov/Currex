package com.example.currex.data.database.mappers

import com.example.currex.data.database.models.CurrencyChartEntity
import com.example.currex.domain.Mapper
import com.example.currex.domain.models.CurrencyChart

class CurrencyChartDatabaseMapper(
    private val pointMapper: CurrencyChartPointDatabaseMapper
) : Mapper<CurrencyChartEntity, CurrencyChart> {
    override fun domainToModel(domain: CurrencyChart) = CurrencyChartEntity(
        currency = domain.currency, range = domain.range,
        points = domain.points.map(pointMapper::domainToModel)
    )
    override fun modelToDomain(model: CurrencyChartEntity) = CurrencyChart(
        currency = model.currency, range = model.range,
        points = model.points.map(pointMapper::modelToDomain)
    )
}

