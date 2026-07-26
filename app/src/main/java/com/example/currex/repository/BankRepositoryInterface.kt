package com.example.currex.repository

import com.example.currex.domain.models.BankAtm
import com.example.currex.domain.models.BankBranch
import com.example.currex.domain.models.TopBankExchangeRate

interface BankRepositoryInterface {

    suspend fun getTopBanks(currencyList: List<String>): TopBankExchangeRate

    suspend fun getBranches(
        region: String = "",
        bank: String = "",
        limit: Int = 100,
        offset: Int = 0
    ): List<BankBranch>

    suspend fun getNearestBranches(
        latitude: Double,
        longitude: Double,
        limit: Int = 10
    ): List<BankBranch>

    suspend fun getBranchesById(bankId: Int): List<BankBranch>

    suspend fun getAtms(
        limit: Int = 100,
        offset: Int = 0
    ): List<BankAtm>

    suspend fun getAtmsNearest(
        latitude: Double,
        longitude: Double,
        limit: Int = 10
    ): List<BankAtm>

    suspend fun getAtmsByBankId(bankId: Int): List<BankAtm>
}
