package com.example.currex.data.network.mappers

import com.example.currex.domain.Mapper
import com.example.currex.domain.models.BankBranch
import com.example.currex.data.network.models.BankBranchDTO
import javax.inject.Inject

class BankBranchDTOMapper @Inject constructor() : Mapper<BankBranchDTO, BankBranch> {
    override fun domainToModel(domain: BankBranch) = BankBranchDTO(
            id = domain.id,
            code = domain.code,
            type = domain.type,
            bankId = domain.bankId,
            bankName = domain.bankName,
            name = domain.name,
            address = domain.address,
            region = domain.region,
            district = domain.district,
            city = domain.city,
            inn = domain.inn,
            website = domain.website,
            latitude = domain.latitude,
            longitude = domain.longitude,
            openedDate = domain.openedDate,
            modifiedDate = domain.modifiedDate,
            distanceKm = domain.distanceKm
    )

    override fun modelToDomain(model: BankBranchDTO) = BankBranch(
            id = model.id,
            code = model.code,
            type = model.type,
            bankId = model.bankId,
            bankName = model.bankName,
            name = model.name,
            address = model.address,
            region = model.region,
            district = model.district,
            city = model.city,
            inn = model.inn,
            website = model.website,
            latitude = model.latitude,
            longitude = model.longitude,
            openedDate = model.openedDate,
            modifiedDate = model.modifiedDate,
            distanceKm = model.distanceKm
    )
}

