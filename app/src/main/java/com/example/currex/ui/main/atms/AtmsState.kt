package com.example.currex.ui.main.atms

import com.example.currex.domain.models.BankAtm

data class AtmsState(
    val atms: List<BankAtm> = emptyList(),
    val searchQuery: String = "",
    val selectedBankId: Int? = null,
    val latitude: Double? = null,
    val longitude: Double? = null,
    val isLoading: Boolean = false,
    val errorMessage: String? = null,
    val refreshing: Boolean = false,
) {
    val filteredAtms: List<BankAtm>
        get() {
            val query = searchQuery.trim()
            if (query.isEmpty()) return atms.sortedByDistance()

            return atms.filter { atm ->
                atm.bankName.contains(query, ignoreCase = true) ||
                    atm.branchName.contains(query, ignoreCase = true) ||
                    atm.address.contains(query, ignoreCase = true) ||
                    atm.region.contains(query, ignoreCase = true) ||
                    atm.phone.contains(query, ignoreCase = true) ||
                    atm.paymentSystems.contains(query, ignoreCase = true) ||
                    atm.functionality.contains(query, ignoreCase = true) ||
                    atm.terminalCode.contains(query, ignoreCase = true)
            }.sortedByDistance()
        }
}

private fun List<BankAtm>.sortedByDistance(): List<BankAtm> {
    return sortedWith(
        compareBy<BankAtm> { atm ->
            atm.distanceKm.takeIf { it > 0.0 } ?: Double.MAX_VALUE
        }.thenBy { atm ->
            atm.bankName.ifBlank { atm.branchName }
        }
    )
}
