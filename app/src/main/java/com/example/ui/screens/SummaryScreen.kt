package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountBalance
import androidx.compose.material.icons.filled.Badge
import androidx.compose.material.icons.filled.Call
import androidx.compose.material.icons.filled.ContentCopy
import androidx.compose.material.icons.filled.CreditCard
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.PhoneAndroid
import androidx.compose.material.icons.filled.Share
import androidx.compose.material.icons.filled.SpaceBar
import androidx.compose.material.icons.outlined.NotificationsActive
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.data.formatRupiah
import com.example.ui.BillUiState
import com.example.ui.components.BreakdownStackedBar
import com.example.ui.components.DanaCashHeroCard
import com.example.ui.components.DashedDivider
import com.example.ui.components.InfoDetailRow
import com.example.ui.components.KeyValueLine
import com.example.ui.components.LegendDotLabel
import com.example.ui.components.QuickActionTile
import com.example.ui.components.SectionHeader
import com.example.ui.theme.DanaCashColors
import com.example.ui.theme.JetBrainsMono
import com.example.ui.theme.MandiriGold

@Composable
fun SummaryScreen(
    state: BillUiState,
    onCopyVa: () -> Unit,
    onCopyAmount: () -> Unit,
    onCopyId: () -> Unit,
    onCopyPhone: () -> Unit,
    onDialPhone: () -> Unit,
    onToggleVaFormat: () -> Unit,
    onGoToGuide: () -> Unit,
    onAddReminder: () -> Unit,
    onShare: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val bill = state.bill
    val ext = DanaCashColors.extended

    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 8.dp, bottom = 28.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
    ) {
        // Hero Card
        item {
            DanaCashHeroCard(
                bill = bill,
                daysUntilDue = state.daysUntilDue,
                onCopyVaClick = onCopyVa,
                onGuideClick = onGoToGuide,
            )
        }

        // Quick Actions Row
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp),
            ) {
                QuickActionTile(
                    icon = Icons.Outlined.NotificationsActive,
                    label = stringResource(R.string.action_reminder),
                    onClick = onAddReminder,
                    testTag = "quick_reminder_button",
                    modifier = Modifier.weight(1f),
                )
                QuickActionTile(
                    icon = Icons.Filled.Share,
                    label = stringResource(R.string.action_share),
                    onClick = onShare,
                    testTag = "quick_share_button",
                    modifier = Modifier.weight(1f),
                )
            }
        }

        // Virtual Account Spotlight Card
        item {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(24.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                elevation = CardDefaults.cardElevation(defaultElevation = 1.dp),
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(18.dp),
                    verticalArrangement = Arrangement.spacedBy(14.dp),
                ) {
                    SectionHeader(
                        title = stringResource(R.string.section_va_title),
                        subtitle = stringResource(R.string.section_va_subtitle),
                        trailing = {
                            // Crisp Mandiri brand badge
                            Surface(
                                color = ext.mandiriSurface,
                                shape = RoundedCornerShape(10.dp),
                            ) {
                                Row(
                                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(5.dp),
                                ) {
                                    Box(
                                        modifier = Modifier
                                            .size(8.dp)
                                            .clip(RoundedCornerShape(50))
                                            .background(MandiriGold)
                                    )
                                    Text(
                                        text = bill.paymentBank,
                                        style = MaterialTheme.typography.labelSmall.copy(
                                            fontWeight = FontWeight.Bold,
                                            letterSpacing = 0.8.sp,
                                        ),
                                        color = ext.mandiriAccent,
                                    )
                                }
                            }
                        },
                    )

                    // Beneficiary line
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                    ) {
                        Icon(
                            imageVector = Icons.Filled.AccountBalance,
                            contentDescription = null,
                            tint = ext.mandiriAccent,
                            modifier = Modifier.size(18.dp),
                        )
                        Text(
                            text = bill.beneficiaryName,
                            style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                            color = MaterialTheme.colorScheme.onSurface,
                        )
                    }

                    // VA Code Box
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(16.dp))
                            .background(MaterialTheme.colorScheme.surfaceContainerHigh)
                            .border(
                                width = 1.dp,
                                color = MaterialTheme.colorScheme.outline.copy(alpha = 0.55f),
                                shape = RoundedCornerShape(16.dp),
                            )
                            .padding(horizontal = 14.dp, vertical = 12.dp),
                        verticalArrangement = Arrangement.spacedBy(6.dp),
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween,
                        ) {
                            Text(
                                text = "Kode Virtual Account",
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                            )
                            IconButton(
                                onClick = onToggleVaFormat,
                                modifier = Modifier.testTag("toggle_va_format_button"),
                            ) {
                                Icon(
                                    imageVector = Icons.Filled.SpaceBar,
                                    contentDescription = stringResource(R.string.cd_toggle_va_format),
                                    tint = MaterialTheme.colorScheme.primary,
                                    modifier = Modifier.size(18.dp),
                                )
                            }
                        }
                        Text(
                            text = if (state.showSpacedVa) bill.formattedVaSpaced else bill.virtualAccountCode,
                            style = MaterialTheme.typography.titleLarge.copy(
                                fontFamily = JetBrainsMono,
                                fontSize = 19.sp,
                                letterSpacing = if (state.showSpacedVa) 1.0.sp else 0.4.sp,
                                fontWeight = FontWeight.Bold,
                                fontFeatureSettings = "tnum",
                            ),
                            color = MaterialTheme.colorScheme.onSurface,
                            maxLines = 1,
                        )
                        Spacer(Modifier.height(2.dp))
                        Button(
                            onClick = onCopyVa,
                            shape = RoundedCornerShape(12.dp),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = MaterialTheme.colorScheme.primary,
                                contentColor = MaterialTheme.colorScheme.onPrimary,
                            ),
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(48.dp)
                                .testTag("va_card_copy_button"),
                        ) {
                            Icon(
                                imageVector = Icons.Filled.ContentCopy,
                                contentDescription = null,
                                modifier = Modifier.size(17.dp),
                            )
                            Spacer(Modifier.width(8.dp))
                            Text(
                                text = stringResource(R.string.action_copy_va),
                                style = MaterialTheme.typography.labelLarge,
                            )
                        }
                    }

                    DashedDivider()

                    // Total Payment Row with Copy Button
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween,
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = "Jumlah total",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                            )
                            Text(
                                text = formatRupiah(bill.totalAmount),
                                style = MaterialTheme.typography.titleLarge.copy(
                                    fontFamily = JetBrainsMono,
                                    fontWeight = FontWeight.Bold,
                                    fontFeatureSettings = "tnum",
                                ),
                                color = MaterialTheme.colorScheme.primary,
                            )
                        }
                        Surface(
                            onClick = onCopyAmount,
                            shape = RoundedCornerShape(12.dp),
                            color = MaterialTheme.colorScheme.primaryContainer,
                            modifier = Modifier
                                .height(48.dp)
                                .testTag("copy_total_amount_button"),
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 14.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(6.dp),
                            ) {
                                Icon(
                                    imageVector = Icons.Filled.ContentCopy,
                                    contentDescription = stringResource(R.string.cd_copy_amount),
                                    tint = MaterialTheme.colorScheme.onPrimaryContainer,
                                    modifier = Modifier.size(16.dp),
                                )
                                Text(
                                    text = "Salin",
                                    style = MaterialTheme.typography.labelLarge,
                                    color = MaterialTheme.colorScheme.onPrimaryContainer,
                                )
                            }
                        }
                    }
                }
            }
        }

        // Detail Tagihan Card with Breakdown Bar
        item {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(24.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                elevation = CardDefaults.cardElevation(defaultElevation = 1.dp),
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(18.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp),
                ) {
                    SectionHeader(
                        title = stringResource(R.string.section_breakdown_title),
                        subtitle = "Tenor ${bill.tenorDays} hari (${bill.disbursementDateLabel} → ${bill.dueDateDisplay})",
                    )

                    BreakdownStackedBar(disbursementRatio = bill.disbursementRatio)

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                    ) {
                        LegendDotLabel(
                            color = ext.principalBar,
                            label = "Pencairan (${bill.disbursementPercent}%)",
                            value = formatRupiah(bill.disbursementAmount),
                        )
                        LegendDotLabel(
                            color = ext.feeBar,
                            label = "Biaya layanan (${bill.feePercent}%)",
                            value = formatRupiah(bill.serviceAndAdminFee),
                        )
                    }

                    HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)

                    Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                        KeyValueLine(
                            label = "Tanggal pencairan",
                            value = bill.disbursementDateLabel,
                            isMono = true,
                        )
                        KeyValueLine(
                            label = "Jumlah pencairan",
                            value = formatRupiah(bill.disbursementAmount),
                            isMono = true,
                        )
                        KeyValueLine(
                            label = "Biaya layanan & administrasi",
                            value = formatRupiah(bill.serviceAndAdminFee),
                            isMono = true,
                        )
                        KeyValueLine(
                            label = "Jumlah pokok",
                            value = formatRupiah(bill.principalAmount),
                            isMono = true,
                            bold = true,
                            valueColor = MaterialTheme.colorScheme.primary,
                        )
                        KeyValueLine(
                            label = "Jatuh Tempo",
                            value = bill.dueDateDisplay,
                            bold = true,
                        )
                    }

                    // Verification summary note matching exact bill total
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(12.dp))
                            .background(ext.goldContainer.copy(alpha = 0.65f))
                            .padding(horizontal = 12.dp, vertical = 10.dp),
                        verticalAlignment = Alignment.Top,
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                    ) {
                        Icon(
                            imageVector = Icons.Filled.Info,
                            contentDescription = null,
                            tint = ext.goldOnContainer,
                            modifier = Modifier
                                .padding(top = 1.dp)
                                .size(16.dp),
                        )
                        Text(
                            text = stringResource(R.string.note_amount_verified),
                            style = MaterialTheme.typography.bodySmall,
                            color = ext.goldOnContainer,
                        )
                    }
                }
            }
        }

        // Informasi Pengguna Card
        item {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(24.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                elevation = CardDefaults.cardElevation(defaultElevation = 1.dp),
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(18.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    SectionHeader(
                        title = stringResource(R.string.section_user_title),
                        subtitle = "Data akun terdaftar pada ringkasan tagihan",
                    )

                    InfoDetailRow(
                        label = "ID Pengguna",
                        value = bill.userId,
                        icon = Icons.Filled.Badge,
                        isMono = true,
                        emphasize = true,
                        trailingActionIcon = Icons.Filled.ContentCopy,
                        trailingActionDesc = stringResource(R.string.cd_copy_id),
                        trailingActionTag = "copy_user_id_button",
                        onTrailingAction = onCopyId,
                    )
                    HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.6f))
                    InfoDetailRow(
                        label = "Nama",
                        value = bill.userName,
                        icon = Icons.Filled.Person,
                    )
                    HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.6f))
                    InfoDetailRow(
                        label = "No. HP",
                        value = bill.phoneNumber,
                        icon = Icons.Filled.PhoneAndroid,
                        isMono = true,
                        secondaryActionIcon = Icons.Filled.Call,
                        secondaryActionDesc = stringResource(R.string.cd_call_phone),
                        secondaryActionTag = "call_phone_button",
                        onSecondaryAction = onDialPhone,
                        trailingActionIcon = Icons.Filled.ContentCopy,
                        trailingActionDesc = stringResource(R.string.cd_copy_phone),
                        trailingActionTag = "copy_phone_button",
                        onTrailingAction = onCopyPhone,
                    )
                    HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.6f))
                    InfoDetailRow(
                        label = "Bank",
                        value = bill.userBank,
                        icon = Icons.Filled.AccountBalance,
                    )
                    HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.6f))
                    InfoDetailRow(
                        label = "Rekening",
                        value = bill.maskedAccount,
                        icon = Icons.Filled.CreditCard,
                        isMono = true,
                    )
                }
            }
        }
    }
}
