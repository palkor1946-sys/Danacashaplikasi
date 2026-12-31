package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.ui.BillViewModel
import com.example.ui.DanaCashApp
import com.example.ui.theme.DanaCashTheme

class MainActivity : ComponentActivity() {
    private val billViewModel: BillViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val state by billViewModel.uiState.collectAsStateWithLifecycle()
            val darkTheme = state.darkModeOverride ?: isSystemInDarkTheme()

            DanaCashTheme(darkTheme = darkTheme) {
                DanaCashApp(
                    state = state,
                    isDarkTheme = darkTheme,
                    onSelectTab = billViewModel::selectTab,
                    onSelectChannel = billViewModel::selectChannel,
                    onToggleVaFormat = billViewModel::toggleVaFormat,
                    onToggleStep = billViewModel::toggleStepCompleted,
                    onToggleChecklist = billViewModel::toggleChecklistItem,
                    onToggleTheme = { billViewModel.toggleTheme(darkTheme) },
                )
            }
        }
    }
}
