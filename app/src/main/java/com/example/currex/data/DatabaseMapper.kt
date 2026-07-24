package com.example.currex.data

import androidx.room.PrimaryKey
import com.example.currex.domain.Currency
import com.example.currex.domain.Mapper
import kotlin.String

class DatabaseMapper : Mapper<CurrencyEntity, Currency> {
    override fun domainToModel(domain: Currency): CurrencyEntity {
        return CurrencyEntity(
        code       = domain.code,
        currencyId = domain.currency,
        date       = domain.date,
        diff       = domain.diff,
        flagUrl    = domain.flagUrl,
        nameEn     = domain.nameEn,
        nameRu     = domain.nameRu,
        nameUz     = domain.nameUz,
        price      = domain.price,
        trend      = domain.trend
        )
    }

    override fun modelToDomain(model: CurrencyEntity): Currency {
        return Currency(
            code       = model.code,
            currency   = model.currencyId,
            date       = model.date,
            diff       = model.diff,
            flagUrl    = model.flagUrl,
            nameEn     = model.nameEn,
            nameRu     = model.nameRu,
            nameUz     = model.nameUz,
            price      = model.price,
            trend      = model.trend
        )
    }

}