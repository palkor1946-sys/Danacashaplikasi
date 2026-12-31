package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountBalance
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.ContentCopy
import androidx.compose.material.icons.filled.PhoneIphone
import androidx.compose.material.icons.filled.Security
import androidx.compose.material.icons.outlined.Circle
import androidx.compose.material.icons.outlined.PointOfSale
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.data.ChecklistItem
import com.example.data.PaymentChannel
import com.example.data.PaymentStep
import com.example.data.PrePaymentChecklist
import com.example.data.formatRupiah
import com.example.ui.BillUiState
import com.example.ui.components.SectionHeader
import com.example.ui.theme.DanaCashColors
import com.example.ui.theme.JetBrainsMono
import com.example.ui.theme.MandiriGold

@Composable
fun PaymentGuideScreen(
    state: BillUiState,
    onBack: () -> Unit,
    onSelectChannel: (PaymentChannel) -> Unit,
    onToggleStep: (String) -> Unit,
    onToggleChecklist: (String) -> Unit,
    onCopyVa: () -> Unit,
    onCopyAmount: () -> Unit,
    modifier: Modifier = Modifier,
) {
    BackHandler(onBack = onBack)

    val bill = state.bill
    val ext = DanaCashColors.extended
    val channel = state.selectedChannel
    val completedCount = channel.steps.count { it.id in state.completedStepIds }
    val progress by animateFloatAsState(
        targetValue = if (channel.steps.isNotEmpty()) completedCount.toFloat() / channel.steps.size else 0f,
        label = "guideProgress",
    )

    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 8.dp, bottom = 28.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
    ) {
        // Quick VA Copy Strip
        item {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(22.dp),
                colors = CardDefaults.cardColors(containerColor = ext.mandiriSurface),
                border = BorderStroke(1.dp, ext.mandiriAccent.copy(alpha = 0.22f)),
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp),
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween,
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(6.dp),
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(9.dp)
                                    .clip(CircleShape)
                                    .background(MandiriGold)
                            )
                            Text(
                                text = "PERMATA VA • ${bill.beneficiaryName}",
                                style = MaterialTheme.typography.labelSmall.copy(
                                    fontWeight = FontWeight.Bold,
                                    letterSpacing = 0.4.sp,
                                ),
                                color = ext.mandiriAccent,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis,
                            )
                        }
                    }

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween,
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = if (state.showSpacedVa) bill.formattedVaSpaced else bill.virtualAccountCode,
                                style = MaterialTheme.typography.titleMedium.copy(
                                    fontFamily = JetBrainsMono,
                                    fontWeight = FontWeight.Bold,
                                    fontFeatureSettings = "tnum",
                                ),
                                color = ext.mandiriAccent,
                                maxLines = 1,
                            )
                            Text(
                                text = formatRupiah(bill.totalAmount),
                                style = MaterialTheme.typography.bodySmall.copy(
                                    fontFamily = JetBrainsMono,
                                    fontWeight = FontWeight.SemiBold,
                                ),
                                color = ext.mandiriAccent.copy(alpha = 0.85f),
                            )
                        }
                        Surface(
                            onClick = onCopyVa,
                            shape = RoundedCornerShape(12.dp),
                            color = ext.mandiriAccent,
                            modifier = Modifier
                                .height(48.dp)
                                .testTag("guide_copy_va_button"),
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 14.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(6.dp),
                            ) {
                                Icon(
                                    imageVector = Icons.Filled.ContentCopy,
                                    contentDescription = stringResource(R.string.cd_copy_va),
                                    tint = MaterialTheme.colorScheme.surface,
                                    modifier = Modifier.size(16.dp),
                                )
                                Text(
                                    text = "Salin VA",
                                    style = MaterialTheme.typography.labelLarge,
                                    color = MaterialTheme.colorScheme.surface,
                                )
                            }
                        }
                    }
                }
            }
        }

        // Channel Tabs
        item {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                SectionHeader(
                    title = stringResource(R.string.section_guide_title),
                    subtitle = channel.subtitle,
                )

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    PaymentChannel.entries.forEach { item ->
                        val selected = item == channel
                        val bgColor by animateColorAsState(
                            if (selected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.surface,
                            label = "channelBg",
                        )
                        val contentColor by animateColorAsState(
                            if (selected) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onSurfaceVariant,
                            label = "channelFg",
                        )
                        Surface(
                            onClick = { onSelectChannel(item) },
                            shape = RoundedCornerShape(14.dp),
                            color = bgColor,
                            border = BorderStroke(
                                width = 1.dp,
                                color = if (selected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.outlineVariant,
                            ),
                            modifier = Modifier
                                .weight(1f)
                                .height(48.dp)
                                .testTag("channel_${item.id}_tab"),
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 6.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.Center,
                            ) {
                                Icon(
                                    imageVector = channelIcon(item),
                                    contentDescription = null,
                                    tint = contentColor,
                                    modifier = Modifier.size(16.dp),
                                )
                                Spacer(Modifier.width(5.dp))
                                Text(
                                    text = item.label,
                                    style = MaterialTheme.typography.labelSmall.copy(
                                        fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium,
                                    ),
                                    color = contentColor,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis,
                                )
                            }
                        }
                    }
                }

                // Step completion progress
                Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                    ) {
                        Text(
                            text = "Progres langkah ${channel.label}",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                        )
                        Text(
                            text = "$completedCount/${channel.steps.size} selesai",
                            style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                            color = if (completedCount == channel.steps.size) ext.paidInk else MaterialTheme.colorScheme.primary,
                        )
                    }
                    LinearProgressIndicator(
                        progress = { progress },
                        color = if (completedCount == channel.steps.size) ext.paidInk else MaterialTheme.colorScheme.primary,
                        trackColor = MaterialTheme.colorScheme.surfaceVariant,
                        strokeCap = StrokeCap.Round,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(8.dp)
                            .clip(RoundedCornerShape(50)),
                    )
                }
            }
        }

        // Steps List
        itemsIndexed(channel.steps, key = { _, step -> step.id }) { index, step ->
            val isDone = step.id in state.completedStepIds
            val showCopyVaAction = index == 2
            val showCopyAmountAction = index == 3
            StepGuideCard(
                stepNumber = index + 1,
                step = step,
                isDone = isDone,
                onToggle = { onToggleStep(step.id) },
                inlineActionLabel = when {
                    showCopyVaAction -> "Salin VA"
                    showCopyAmountAction -> "Salin Nominal"
                    else -> null
                },
                onInlineAction = when {
                    showCopyVaAction -> onCopyVa
                    showCopyAmountAction -> onCopyAmount
                    else -> null
                },
            )
        }

        // Pre-payment Verification Checklist
        item {
            Spacer(Modifier.height(4.dp))
            SectionHeader(
                title = stringResource(R.string.section_checklist_title),
                subtitle = "Ketuk setiap poin untuk memverifikasi sebelum konfirmasi bayar",
            )
        }

        items(PrePaymentChecklist, key = { it.id }) { item ->
            val checked = item.id in state.checkedItemIds
            ChecklistCard(
                item = item,
                checked = checked,
                onToggle = { onToggleChecklist(item.id) },
            )
        }

        // Security reminder banner
        item {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(16.dp))
                    .background(MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.55f))
                    .border(
                        width = 1.dp,
                        color = MaterialTheme.colorScheme.primary.copy(alpha = 0.2f),
                        shape = RoundedCornerShape(16.dp),
                    )
                    .padding(14.dp),
                verticalAlignment = Alignment.Top,
                horizontalArrangement = Arrangement.spacedBy(10.dp),
            ) {
                Icon(
                    imageVector = Icons.Filled.Security,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.primary,
                    modifier = Modifier
                        .padding(top = 1.dp)
                        .size(20.dp),
                )
                Text(
                    text = stringResource(R.string.note_security_reminder),
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onPrimaryContainer,
                )
            }
        }
    }
}

private fun channelIcon(channel: PaymentChannel): ImageVector = when (channel) {
    PaymentChannel.PERMATA_MOBILE -> Icons.Filled.PhoneIphone
    PaymentChannel.ATM -> Icons.Outlined.PointOfSale
    PaymentChannel.OTHER_BANK -> Icons.Filled.AccountBalance
}

@Composable
private fun StepGuideCard(
    stepNumber: Int,
    step: PaymentStep,
    isDone: Boolean,
    onToggle: () -> Unit,
    inlineActionLabel: String? = null,
    onInlineAction: (() -> Unit)? = null,
) {
    val ext = DanaCashColors.extended
    val containerBg by animateColorAsState(
        if (isDone) ext.paidBg.copy(alpha = 0.55f) else MaterialTheme.colorScheme.surface,
        label = "stepBg",
    )
    val borderCol by animateColorAsState(
        if (isDone) ext.paidInk.copy(alpha = 0.35f) else MaterialTheme.colorScheme.outlineVariant,
        label = "stepBorder",
    )

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(18.dp))
            .clickable(onClick = onToggle)
            .testTag("step_card_${step.id}"),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = containerBg),
        border = BorderStroke(1.dp, borderCol),
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp),
            verticalAlignment = Alignment.Top,
            horizontalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            Box(
                modifier = Modifier
                    .size(30.dp)
                    .clip(CircleShape)
                    .background(if (isDone) ext.paidInk else MaterialTheme.colorScheme.primaryContainer),
                contentAlignment = Alignment.Center,
            ) {
                if (isDone) {
                    Icon(
                        imageVector = Icons.Filled.Check,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.surface,
                        modifier = Modifier.size(16.dp),
                    )
                } else {
                    Text(
                        text = "$stepNumber",
                        style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold),
                        color = MaterialTheme.colorScheme.onPrimaryContainer,
                    )
                }
            }

            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(4.dp),
            ) {
                Text(
                    text = step.title,
                    style = MaterialTheme.typography.titleSmall.copy(
                        textDecoration = if (isDone) TextDecoration.LineThrough else TextDecoration.None,
                    ),
                    color = MaterialTheme.colorScheme.onSurface,
                )
                Text(
                    text = step.detail,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
                if (inlineActionLabel != null && onInlineAction != null) {
                    Spacer(Modifier.height(4.dp))
                    Surface(
                        onClick = onInlineAction,
                        shape = RoundedCornerShape(10.dp),
                        color = MaterialTheme.colorScheme.primaryContainer,
                        modifier = Modifier.height(48.dp),
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 12.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(6.dp),
                        ) {
                            Icon(
                                imageVector = Icons.Filled.ContentCopy,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.onPrimaryContainer,
                                modifier = Modifier.size(15.dp),
                            )
                            Text(
                                text = inlineActionLabel,
                                style = MaterialTheme.typography.labelMedium,
                                color = MaterialTheme.colorScheme.onPrimaryContainer,
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun ChecklistCard(
    item: ChecklistItem,
    checked: Boolean,
    onToggle: () -> Unit,
) {
    val ext = DanaCashColors.extended
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(16.dp))
            .clickable(onClick = onToggle)
            .testTag("checklist_${item.id}"),
        shape = RoundedCornerShape(16.dp),
        color = if (checked) ext.paidBg.copy(alpha = 0.45f) else MaterialTheme.colorScheme.surface,
        border = BorderStroke(
            width = 1.dp,
            color = if (checked) ext.paidInk.copy(alpha = 0.3f) else MaterialTheme.colorScheme.outlineVariant,
        ),
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 14.dp, vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            Icon(
                imageVector = if (checked) Icons.Filled.CheckCircle else Icons.Outlined.Circle,
                contentDescription = null,
                tint = if (checked) ext.paidInk else MaterialTheme.colorScheme.outline,
                modifier = Modifier.size(22.dp),
            )
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = item.title,
                    style = MaterialTheme.typography.titleSmall,
                    color = MaterialTheme.colorScheme.onSurface,
                )
                Text(
                    text = item.subtitle,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
        }
    }
}
