package com.example.ui

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountBalanceWallet
import androidx.compose.material.icons.filled.DarkMode
import androidx.compose.material.icons.filled.LightMode
import androidx.compose.material.icons.filled.ReceiptLong
import androidx.compose.material.icons.filled.Share
import androidx.compose.material.icons.filled.Summarize
import androidx.compose.material.icons.outlined.AccountBalanceWallet
import androidx.compose.material.icons.outlined.ReceiptLong
import androidx.compose.material.icons.outlined.Summarize
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.ui.screens.PaymentGuideScreen
import com.example.ui.screens.ReceiptScreen
import com.example.ui.screens.SummaryScreen
import kotlinx.coroutines.launch

private data class NavDestination(
    val tab: AppTab,
    val labelRes: Int,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector,
    val testTag: String,
)

private val AppDestinations = listOf(
    NavDestination(
        tab = AppTab.SUMMARY,
        labelRes = R.string.nav_summary,
        selectedIcon = Icons.Filled.Summarize,
        unselectedIcon = Icons.Outlined.Summarize,
        testTag = "nav_summary_tab",
    ),
    NavDestination(
        tab = AppTab.PAYMENT,
        labelRes = R.string.nav_payment,
        selectedIcon = Icons.Filled.AccountBalanceWallet,
        unselectedIcon = Icons.Outlined.AccountBalanceWallet,
        testTag = "nav_payment_tab",
    ),
    NavDestination(
        tab = AppTab.RECEIPT,
        labelRes = R.string.nav_receipt,
        selectedIcon = Icons.Filled.ReceiptLong,
        unselectedIcon = Icons.Outlined.ReceiptLong,
        testTag = "nav_receipt_tab",
    ),
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DanaCashApp(
    state: BillUiState,
    isDarkTheme: Boolean,
    onSelectTab: (AppTab) -> Unit,
    onSelectChannel: (com.example.data.PaymentChannel) -> Unit,
    onToggleVaFormat: () -> Unit,
    onToggleStep: (String) -> Unit,
    onToggleChecklist: (String) -> Unit,
    onToggleTheme: () -> Unit,
) {
    val context = LocalContext.current
    val haptics = LocalHapticFeedback.current
    val snackbarHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()

    fun notify(message: String) {
        scope.launch {
            snackbarHostState.currentSnackbarData?.dismiss()
            snackbarHostState.showSnackbar(message)
        }
    }

    val bill = state.bill
    val handleCopyVa = {
        copyTextToClipboard(context, "Kode VA Permata", bill.virtualAccountCode)
        haptics.performHapticFeedback(HapticFeedbackType.TextHandleMove)
        notify(context.getString(R.string.action_copied_va))
    }
    val handleCopyAmount = {
        copyTextToClipboard(context, "Total Tagihan", bill.totalAmount.toString())
        haptics.performHapticFeedback(HapticFeedbackType.TextHandleMove)
        notify(context.getString(R.string.action_copied_amount))
    }
    val handleCopyId = {
        copyTextToClipboard(context, "ID Dana Cash", bill.userId)
        haptics.performHapticFeedback(HapticFeedbackType.TextHandleMove)
        notify(context.getString(R.string.action_copied_id))
    }
    val handleCopyPhone = {
        copyTextToClipboard(context, "No. HP", bill.phoneNumber)
        haptics.performHapticFeedback(HapticFeedbackType.TextHandleMove)
        notify(context.getString(R.string.action_copied_phone))
    }
    val handleCopySummary = {
        val text = bill.formatShareText()
        copyTextToClipboard(context, "Ringkasan Tagihan Dana Cash", text)
        haptics.performHapticFeedback(HapticFeedbackType.TextHandleMove)
        notify(context.getString(R.string.action_copied_summary))
    }
    val handleShare = {
        shareBillSummary(context, bill)
    }
    val handleReminder = {
        val opened = openDueDateReminder(context, bill)
        if (!opened) notify(context.getString(R.string.no_calendar_app))
    }
    val handleDial = {
        val opened = dialPhoneNumber(context, bill.phoneNumber)
        if (!opened) notify(context.getString(R.string.no_dialer_app))
    }

    BoxWithConstraints(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        val useRail = maxWidth >= 600.dp

        Scaffold(
            modifier = Modifier.fillMaxSize(),
            contentWindowInsets = WindowInsets.safeDrawing,
            containerColor = MaterialTheme.colorScheme.background,
            snackbarHost = { SnackbarHost(hostState = snackbarHostState) },
            topBar = {
                TopAppBar(
                    colors = TopAppBarDefaults.topAppBarColors(
                        containerColor = MaterialTheme.colorScheme.background,
                        titleContentColor = MaterialTheme.colorScheme.onBackground,
                    ),
                    title = {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(10.dp),
                        ) {
                            Image(
                                painter = painterResource(id = R.drawable.dana_cash_logo),
                                contentDescription = stringResource(R.string.cd_brand_logo),
                                contentScale = ContentScale.Crop,
                                modifier = Modifier
                                    .size(34.dp)
                                    .clip(RoundedCornerShape(10.dp)),
                            )
                            Column {
                                Text(
                                    text = stringResource(R.string.app_name),
                                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                                )
                                Text(
                                    text = stringResource(R.string.header_subtitle),
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                )
                            }
                        }
                    },
                    actions = {
                        IconButton(
                            onClick = onToggleTheme,
                            modifier = Modifier.testTag("toggle_theme_button"),
                        ) {
                            Icon(
                                imageVector = if (isDarkTheme) Icons.Filled.LightMode else Icons.Filled.DarkMode,
                                contentDescription = stringResource(R.string.cd_toggle_theme),
                                tint = MaterialTheme.colorScheme.onSurfaceVariant,
                            )
                        }
                        IconButton(
                            onClick = handleShare,
                            modifier = Modifier.testTag("topbar_share_button"),
                        ) {
                            Icon(
                                imageVector = Icons.Filled.Share,
                                contentDescription = stringResource(R.string.cd_share_summary),
                                tint = MaterialTheme.colorScheme.onSurfaceVariant,
                            )
                        }
                    },
                )
            },
            bottomBar = {
                if (!useRail) {
                    NavigationBar(
                        containerColor = MaterialTheme.colorScheme.surface,
                        tonalElevation = 2.dp,
                    ) {
                        AppDestinations.forEach { dest ->
                            val selected = state.selectedTab == dest.tab
                            NavigationBarItem(
                                selected = selected,
                                onClick = { onSelectTab(dest.tab) },
                                icon = {
                                    Icon(
                                        imageVector = if (selected) dest.selectedIcon else dest.unselectedIcon,
                                        contentDescription = stringResource(dest.labelRes),
                                    )
                                },
                                label = {
                                    Text(
                                        text = stringResource(dest.labelRes),
                                        style = MaterialTheme.typography.labelMedium,
                                    )
                                },
                                colors = NavigationBarItemDefaults.colors(
                                    selectedIconColor = MaterialTheme.colorScheme.onPrimaryContainer,
                                    selectedTextColor = MaterialTheme.colorScheme.primary,
                                    indicatorColor = MaterialTheme.colorScheme.primaryContainer,
                                    unselectedIconColor = MaterialTheme.colorScheme.onSurfaceVariant,
                                    unselectedTextColor = MaterialTheme.colorScheme.onSurfaceVariant,
                                ),
                                modifier = Modifier.testTag(dest.testTag),
                            )
                        }
                    }
                }
            },
        ) { innerPadding ->
            Row(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding),
            ) {
                if (useRail) {
                    NavigationRail(
                        containerColor = MaterialTheme.colorScheme.surface,
                        modifier = Modifier.fillMaxHeight(),
                    ) {
                        AppDestinations.forEach { dest ->
                            val selected = state.selectedTab == dest.tab
                            NavigationRailItem(
                                selected = selected,
                                onClick = { onSelectTab(dest.tab) },
                                icon = {
                                    Icon(
                                        imageVector = if (selected) dest.selectedIcon else dest.unselectedIcon,
                                        contentDescription = stringResource(dest.labelRes),
                                    )
                                },
                                label = { Text(stringResource(dest.labelRes)) },
                                modifier = Modifier.testTag(dest.testTag),
                            )
                        }
                    }
                }

                Box(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxHeight(),
                    contentAlignment = Alignment.TopCenter,
                ) {
                    AnimatedContent(
                        targetState = state.selectedTab,
                        transitionSpec = { fadeIn() togetherWith fadeOut() },
                        label = "tabTransition",
                        modifier = Modifier
                            .fillMaxWidth()
                            .widthIn(max = 720.dp),
                    ) { tab ->
                        when (tab) {
                            AppTab.SUMMARY -> SummaryScreen(
                                state = state,
                                onCopyVa = handleCopyVa,
                                onCopyAmount = handleCopyAmount,
                                onCopyId = handleCopyId,
                                onCopyPhone = handleCopyPhone,
                                onDialPhone = handleDial,
                                onToggleVaFormat = onToggleVaFormat,
                                onGoToGuide = { onSelectTab(AppTab.PAYMENT) },
                                onAddReminder = handleReminder,
                                onShare = handleShare,
                            )

                            AppTab.PAYMENT -> PaymentGuideScreen(
                                state = state,
                                onBack = { onSelectTab(AppTab.SUMMARY) },
                                onSelectChannel = onSelectChannel,
                                onToggleStep = onToggleStep,
                                onToggleChecklist = onToggleChecklist,
                                onCopyVa = handleCopyVa,
                                onCopyAmount = handleCopyAmount,
                            )

                            AppTab.RECEIPT -> ReceiptScreen(
                                state = state,
                                onBack = { onSelectTab(AppTab.SUMMARY) },
                                onCopySummaryText = handleCopySummary,
                                onShare = handleShare,
                            )
                        }
                    }
                }
            }
        }
    }
}
