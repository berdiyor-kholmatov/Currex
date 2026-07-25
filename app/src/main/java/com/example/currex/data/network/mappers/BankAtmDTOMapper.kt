package com.example.currex.data.network.mappers

import com.example.currex.domain.Mapper
import com.example.currex.domain.models.BankAtm
import com.example.currex.data.network.models.BankAtmDTO
import javax.inject.Inject

class BankAtmDTOMapper @Inject constructor() : Mapper<BankAtmDTO, BankAtm> {
    override fun domainToModel(domain: BankAtm) = BankAtmDTO(
            id = domain.id,
            cbuId = domain.cbuId,
            bankId = domain.bankId,
            bankName = domain.bankName,
            branchName = domain.branchName,
            branchCode = domain.branchCode,
            terminalCode = domain.terminalCode,
            merchantCode = domain.merchantCode,
            locationType = domain.locationType,
            processingCenter = domain.processingCenter,
            paymentSystems = domain.paymentSystems,
            functionality = domain.functionality,
            address = domain.address,
            region = domain.region,
            phone = domain.phone,
            latitude = domain.latitude,
            longitude = domain.longitude,
            distanceKm = domain.distanceKm
    )

    override fun modelToDomain(model: BankAtmDTO) = BankAtm(
            id = model.id,
            cbuId = model.cbuId,
            bankId = model.bankId,
            bankName = model.bankName,
            branchName = model.branchName,
            branchCode = model.branchCode,
            terminalCode = model.terminalCode,
            merchantCode = model.merchantCode,
            locationType = model.locationType,
            processingCenter = model.processingCenter,
            paymentSystems = model.paymentSystems,
            functionality = model.functionality,
            address = model.address,
            region = model.region,
            phone = model.phone,
            latitude = model.latitude,
            longitude = model.longitude,
            distanceKm = model.distanceKm
    )
}

