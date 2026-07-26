package com.example.currex.repository

import com.example.currex.data.network.NetworkSource
import com.example.currex.data.network.mappers.BankAtmDTOMapper
import com.example.currex.data.network.mappers.BankBranchDTOMapper
import com.example.currex.data.network.mappers.TopBankExchangeRateDTOMapper
import com.example.currex.domain.models.BankAtm
import com.example.currex.domain.models.BankBranch
import com.example.currex.domain.models.TopBankExchangeRate
import javax.inject.Inject

class BankRepository @Inject constructor(
    private val networkSource: NetworkSource,
    private val bankAtmMapper: BankAtmDTOMapper,
    private val bankBranchMapper: BankBranchDTOMapper,
    private val topBankExchangeRateMapper: TopBankExchangeRateDTOMapper
) : BankRepositoryInterface {

    override suspend fun getTopBanks(currencyList: List<String>): TopBankExchangeRate {
        return topBankExchangeRateMapper.modelToDomain(
            networkSource.getTopBanks(currencyList)
        )
    }

    override suspend fun getBranches(
        region: String,
        bank: String,
        limit: Int,
        offset: Int
    ): List<BankBranch> {
        return networkSource.getBranches(region, bank, limit, offset)
            .map(bankBranchMapper::modelToDomain)
    }

    override suspend fun getNearestBranches(
        latitude: Double,
        longitude: Double,
        limit: Int
    ): List<BankBranch> {
        return networkSource.getNearestBranches(latitude, longitude, limit)
            .map(bankBranchMapper::modelToDomain)
    }

    override suspend fun getBranchesById(bankId: Int): List<BankBranch> {
        return networkSource.getBranchesById(bankId)
            .map(bankBranchMapper::modelToDomain)
    }

    override suspend fun getAtms(limit: Int, offset: Int): List<BankAtm> {
        return networkSource.getAtms(limit, offset)
            .map(bankAtmMapper::modelToDomain)
    }

    override suspend fun getAtmsNearest(
        latitude: Double,
        longitude: Double,
        limit: Int
    ): List<BankAtm> {
        return networkSource.getAtmsNearest(latitude, longitude, limit)
            .map(bankAtmMapper::modelToDomain)
    }

    override suspend fun getAtmsByBankId(bankId: Int): List<BankAtm> {
        return networkSource.getAtmsByBankId(bankId)
            .map(bankAtmMapper::modelToDomain)
    }
}
