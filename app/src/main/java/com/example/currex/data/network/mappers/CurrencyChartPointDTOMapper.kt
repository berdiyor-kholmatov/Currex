package com.example.currex.data.network.mappers

import com.example.currex.domain.Mapper
import com.example.currex.domain.models.CurrencyChartPoint
import com.example.currex.data.network.models.CurrencyChartPointDTO
import javax.inject.Inject

class CurrencyChartPointDTOMapper @Inject constructor() : Mapper<CurrencyChartPointDTO, CurrencyChartPoint> {
    override fun domainToModel(domain: CurrencyChartPoint) = CurrencyChartPointDTO(
            date = domain.date,
            price = domain.price
    )

    override fun modelToDomain(model: CurrencyChartPointDTO) = CurrencyChartPoint(
            date = model.date,
            price = model.price
    )
}

