package com.example.currex.data.network.mappers

import com.example.currex.data.network.models.CurrencyDTO
import com.example.currex.domain.Mapper
import com.example.currex.domain.models.Currency
import javax.inject.Inject

class CurrencyDTOMapper @Inject constructor(): Mapper<CurrencyDTO, Currency> {
    override fun domainToModel(domain: Currency): CurrencyDTO {
        return CurrencyDTO(
            code = domain.code,
            currency = domain.currency,
            date = domain.date,
            diff = domain.diff,
            flagUrl = domain.flagUrl,
            nameEn = domain.nameEn,
            nameRu = domain.nameRu,
            nameUz = domain.nameUz,
            price = domain.price,
            trend = domain.trend
        )
    }

    override fun modelToDomain(model: CurrencyDTO): Currency {
        return Currency(
            code = model.code,
            currency = model.currency,
            date = model.date,
            diff = model.diff,
            flagUrl = model.flagUrl,
            nameEn = model.nameEn,
            nameRu = model.nameRu,
            nameUz = model.nameUz,
            price = model.price,
            trend = model.trend
        )
    }
}