package com.example.currex.network

import com.example.currex.domain.Currency
import com.example.currex.domain.Mapper
import javax.inject.Inject
import kotlin.String

class CurrencyDTOMapper @Inject constructor(): Mapper<CurrencyDTO, Currency> {
    override fun domainToModel(domain: Currency): CurrencyDTO {
        return CurrencyDTO(
            id = domain.id,
             Ccy = domain.Ccy,
         CcyNm_EN = domain.CcyNm_EN,
         CcyNm_RU = domain.CcyNm_RU,
         CcyNm_UZ = domain.CcyNm_UZ,
         CcyNm_UZC = domain.CcyNm_UZC,
         Rate = domain.Rate,
         Diff = domain.Diff,
         Date = domain.Date,
        )
    }

    override fun modelToDomain(model: CurrencyDTO): Currency {
        return Currency(
            id = model.id,
            Ccy = model.Ccy,
            CcyNm_EN = model.CcyNm_EN,
            CcyNm_RU = model.CcyNm_RU,
            CcyNm_UZ = model.CcyNm_UZ,
            CcyNm_UZC = model.CcyNm_UZC,
            Rate = model.Rate,
            Diff = model.Diff,
            Date = model.Date,
        )
    }
}