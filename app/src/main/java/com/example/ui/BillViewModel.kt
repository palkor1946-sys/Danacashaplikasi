package com.example.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import com.example.data.BillPreferencesRepository
import com.example.data.BillSummary
import com.example.data.PaymentChannel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

enum class AppTab(val route: String) {
    SUMMARY("summary"),
    PAYMENT("payment"),
    RECEIPT("receipt"),
}

data class BillUiState(
    val bill: BillSummary = BillSummary(),
    val selectedTab: AppTab = AppTab.SUMMARY,
    val selectedChannel: PaymentChannel = PaymentChannel.PERMATA_MOBILE,
    val completedStepIds: Set<String> = emptySet(),
    val checkedItemIds: Set<String> = emptySet(),
    val showSpacedVa: Boolean = true,
    val darkModeOverride: Boolean? = null,
    val daysUntilDue: Int = BillSummary().daysUntilDue(),
)

class BillViewModel(application: Application) : AndroidViewModel(application) {
    private val repository = BillPreferencesRepository(application)

    private val _uiState = MutableStateFlow(loadInitialState())
    val uiState: StateFlow<BillUiState> = _uiState.asStateFlow()

    private fun loadInitialState(): BillUiState {
        val persisted = repository.load()
        val bill = BillSummary()
        return BillUiState(
            bill = bill,
            completedStepIds = persisted.completedStepIds,
            checkedItemIds = persisted.checkedItemIds,
            showSpacedVa = persisted.showSpacedVa,
            darkModeOverride = persisted.darkModeOverride,
            daysUntilDue = bill.daysUntilDue(),
        )
    }

    fun selectTab(tab: AppTab) {
        _uiState.update { it.copy(selectedTab = tab) }
    }

    fun selectChannel(channel: PaymentChannel) {
        _uiState.update { it.copy(selectedChannel = channel) }
    }

    fun toggleVaFormat() {
        _uiState.update { current ->
            val next = !current.showSpacedVa
            repository.saveSpacedVa(next)
            current.copy(showSpacedVa = next)
        }
    }

    fun toggleStepCompleted(stepId: String) {
        _uiState.update { current ->
            val updated = current.completedStepIds.toMutableSet().apply {
                if (!add(stepId)) remove(stepId)
            }.toSet()
            repository.saveCompletedSteps(updated)
            current.copy(completedStepIds = updated)
        }
    }

    fun toggleChecklistItem(itemId: String) {
        _uiState.update { current ->
            val updated = current.checkedItemIds.toMutableSet().apply {
                if (!add(itemId)) remove(itemId)
            }.toSet()
            repository.saveCheckedItems(updated)
            current.copy(checkedItemIds = updated)
        }
    }

    fun toggleTheme(currentlyDark: Boolean) {
        val nextDark = !currentlyDark
        repository.saveDarkModeOverride(nextDark)
        _uiState.update { it.copy(darkModeOverride = nextDark) }
    }
}
