package com.example.currex.data.database.mappers

import com.example.currex.domain.Mapper
import com.example.currex.domain.models.CurrencyChartPoint
import com.example.currex.data.database.models.CurrencyChartPointEntity
class CurrencyChartPointDatabaseMapper : Mapper<CurrencyChartPointEntity, CurrencyChartPoint> {
    override fun domainToModel(domain: CurrencyChartPoint) = CurrencyChartPointEntity(
            date = domain.date,
            price = domain.price
    )

    override fun modelToDomain(model: CurrencyChartPointEntity) = CurrencyChartPoint(
            date = model.date,
            price = model.price
    )
}

