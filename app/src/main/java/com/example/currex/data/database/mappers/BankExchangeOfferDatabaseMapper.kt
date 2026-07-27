package com.example.currex.data.database.mappers

import com.example.currex.domain.Mapper
import com.example.currex.domain.models.BankExchangeOffer
import com.example.currex.data.database.models.BankExchangeOfferEntity
import javax.inject.Inject

class BankExchangeOfferDatabaseMapper @Inject constructor() : Mapper<BankExchangeOfferEntity, BankExchangeOffer> {
    override fun domainToModel(domain: BankExchangeOffer) = BankExchangeOfferEntity(
            bankId = domain.bankId,
            bankName = domain.bankName,
            bankLogo = domain.bankLogo,
            buy = domain.buy,
            sell = domain.sell,
            phone = domain.phone,
            website = domain.website,
            address = domain.address
    )

    override fun modelToDomain(model: BankExchangeOfferEntity) = BankExchangeOffer(
            bankId = model.bankId,
            bankName = model.bankName,
            bankLogo = model.bankLogo,
            buy = model.buy,
            sell = model.sell,
            phone = model.phone,
            website = model.website,
            address = model.address
    )
}

