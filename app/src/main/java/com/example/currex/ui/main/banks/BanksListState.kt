package com.example.currex.ui.main.banks

import com.example.currex.domain.models.BankBranch

data class BanksListState(
    val banks: List<BankBranch> = emptyList(),
    val searchQuery: String = "",
    val selectedRegion: String = "",
    val selectedBank: String = "",
    val latitude: Double? = null,
    val longitude: Double? = null,
    val isLoading: Boolean = false,
    val errorMessage: String? = null,
    val refreshing: Boolean = false,
) {
    val filteredBanks: List<BankBranch>
        get() {
            val query = searchQuery.trim()
            if (query.isEmpty()) return banks.sortedByDistance()

            return banks.filter { bank ->
                bank.bankName.contains(query, ignoreCase = true) ||
                    bank.name.contains(query, ignoreCase = true) ||
                    bank.address.contains(query, ignoreCase = true) ||
                    bank.region.contains(query, ignoreCase = true) ||
                    bank.city.contains(query, ignoreCase = true) ||
                    bank.district.contains(query, ignoreCase = true) ||
                    bank.code.contains(query, ignoreCase = true)
            }.sortedByDistance()
        }
}

private fun List<BankBranch>.sortedByDistance(): List<BankBranch> {
    return sortedWith(
        compareBy<BankBranch> { bank ->
            bank.distanceKm.takeIf { it > 0.0 } ?: Double.MAX_VALUE
        }.thenBy { bank ->
            bank.bankName.ifBlank { bank.name }
        }
    )
}
