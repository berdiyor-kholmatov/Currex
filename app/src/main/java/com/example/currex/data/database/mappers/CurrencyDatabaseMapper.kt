package com.example.currex.data.database.mappers

import com.example.currex.data.database.models.CurrencyEntity
import com.example.currex.domain.Mapper
import com.example.currex.domain.models.Currency
import javax.inject.Inject

class CurrencyDatabaseMapper @Inject constructor() : Mapper<CurrencyEntity, Currency> {
    override fun domainToModel(domain: Currency): CurrencyEntity {
        return CurrencyEntity(
            code = domain.code,
            currencyId = domain.currency,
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

    override fun modelToDomain(model: CurrencyEntity): Currency {
        return Currency(
            code = model.code,
            currency = model.currencyId,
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
