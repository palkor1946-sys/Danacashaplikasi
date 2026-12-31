package com.example.data

import android.content.Context
import android.content.SharedPreferences
import androidx.core.content.edit

data class PersistedBillState(
    val completedStepIds: Set<String> = emptySet(),
    val checkedItemIds: Set<String> = emptySet(),
    val showSpacedVa: Boolean = true,
    val darkModeOverride: Boolean? = null,
)

class BillPreferencesRepository(context: Context) {
    private val prefs: SharedPreferences =
        context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)

    fun load(): PersistedBillState {
        val darkPref = if (prefs.contains(KEY_DARK_MODE)) {
            prefs.getBoolean(KEY_DARK_MODE, false)
        } else {
            null
        }
        return PersistedBillState(
            completedStepIds = prefs.getStringSet(KEY_STEPS_DONE, emptySet()).orEmpty().toSet(),
            checkedItemIds = prefs.getStringSet(KEY_CHECKLIST_DONE, emptySet()).orEmpty().toSet(),
            showSpacedVa = prefs.getBoolean(KEY_SPACED_VA, true),
            darkModeOverride = darkPref,
        )
    }

    fun saveCompletedSteps(stepIds: Set<String>) {
        prefs.edit { putStringSet(KEY_STEPS_DONE, stepIds) }
    }

    fun saveCheckedItems(itemIds: Set<String>) {
        prefs.edit { putStringSet(KEY_CHECKLIST_DONE, itemIds) }
    }

    fun saveSpacedVa(spaced: Boolean) {
        prefs.edit { putBoolean(KEY_SPACED_VA, spaced) }
    }

    fun saveDarkModeOverride(dark: Boolean) {
        prefs.edit { putBoolean(KEY_DARK_MODE, dark) }
    }

    companion object {
        private const val PREFS_NAME = "dana_cash_bill_153007737792000_prefs"
        private const val KEY_STEPS_DONE = "steps_done"
        private const val KEY_CHECKLIST_DONE = "checklist_done"
        private const val KEY_SPACED_VA = "spaced_va"
        private const val KEY_DARK_MODE = "dark_mode_override"
    }
}
