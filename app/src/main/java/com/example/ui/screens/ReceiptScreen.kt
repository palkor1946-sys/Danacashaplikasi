package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.ContentCopy
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Schedule
import androidx.compose.material.icons.filled.Share
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.data.formatRupiah
import com.example.ui.BillUiState
import com.example.ui.components.DashedDivider
import com.example.ui.components.KeyValueLine
import com.example.ui.components.SectionHeader
import com.example.ui.components.SemanticStatusChip
import com.example.ui.theme.DanaCashColors
import com.example.ui.theme.JetBrainsMono
import com.example.ui.theme.VioletDeep
import com.example.ui.theme.VioletMid
import com.example.ui.theme.VioletStart

@Composable
fun ReceiptScreen(
    state: BillUiState,
    onBack: () -> Unit,
    onCopySummaryText: () -> Unit,
    onShare: () -> Unit,
    modifier: Modifier = Modifier,
) {
    BackHandler(onBack = onBack)

    val bill = state.bill

    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 8.dp, bottom = 28.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
    ) {
        // Digital Struk Card
        item {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(24.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
            ) {
                Column(modifier = Modifier.fillMaxWidth()) {
                    // Header brand band
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(
                                Brush.linearGradient(
                                    colors = listOf(VioletStart, VioletMid, VioletDeep),
                                )
                            )
                            .padding(horizontal = 20.dp, vertical = 18.dp),
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween,
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(12.dp),
                            ) {
                                Image(
                                    painter = painterResource(id = R.drawable.dana_cash_logo),
                                    contentDescription = stringResource(R.string.cd_brand_logo),
                                    contentScale = ContentScale.Crop,
                                    modifier = Modifier
                                        .size(44.dp)
                                        .clip(RoundedCornerShape(12.dp))
                                        .border(1.dp, Color.White.copy(alpha = 0.35f), RoundedCornerShape(12.dp)),
                                )
                                Column {
                                    Text(
                                        text = "RINGKASAN TAGIHAN",
                                        style = MaterialTheme.typography.labelSmall.copy(
                                            letterSpacing = 1.0.sp,
                                            fontWeight = FontWeight.Bold,
                                        ),
                                        color = Color.White.copy(alpha = 0.85f),
                                    )
                                    Text(
                                        text = bill.brandName,
                                        style = MaterialTheme.typography.titleLarge,
                                        color = Color.White,
                                    )
                                }
                            }
                            SemanticStatusChip(daysUntilDue = state.daysUntilDue)
                        }
                    }

                    // Receipt Content
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(20.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp),
                    ) {
                        // Amount spotlight
                        Column(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(4.dp),
                        ) {
                            Text(
                                text = stringResource(R.string.label_total_bill),
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                            )
                            Text(
                                text = formatRupiah(bill.totalAmount),
                                style = MaterialTheme.typography.displaySmall.copy(
                                    fontFamily = JetBrainsMono,
                                    fontWeight = FontWeight.Bold,
                                    fontFeatureSettings = "tnum",
                                ),
                                color = MaterialTheme.colorScheme.primary,
                            )
                            Text(
                                text = "${stringResource(R.string.status_waiting)} • Jatuh Tempo ${bill.dueDateDisplay}",
                                style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.Medium),
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                textAlign = TextAlign.Center,
                            )
                        }

                        // Perforated notch divider
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically,
                        ) {
                            DashedDivider(modifier = Modifier.weight(1f))
                        }

                        // INFORMASI PENGGUNA
                        Text(
                            text = "INFORMASI PENGGUNA",
                            style = MaterialTheme.typography.labelSmall.copy(
                                fontWeight = FontWeight.Bold,
                                letterSpacing = 0.8.sp,
                            ),
                            color = MaterialTheme.colorScheme.primary,
                        )
                        Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                            KeyValueLine(label = "ID", value = bill.userId, isMono = true)
                            KeyValueLine(label = "Nama", value = bill.userName)
                            KeyValueLine(label = "No. HP", value = bill.phoneNumber, isMono = true)
                            KeyValueLine(label = "Bank", value = bill.userBank)
                            KeyValueLine(label = "Rekening", value = bill.maskedAccount, isMono = true)
                        }

                        DashedDivider()

                        // DETAIL TAGIHAN
                        Text(
                            text = "DETAIL TAGIHAN",
                            style = MaterialTheme.typography.labelSmall.copy(
                                fontWeight = FontWeight.Bold,
                                letterSpacing = 0.8.sp,
                            ),
                            color = MaterialTheme.colorScheme.primary,
                        )
                        Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                            KeyValueLine(label = "Tanggal pencairan", value = bill.disbursementDateLabel, isMono = true)
                            KeyValueLine(label = "Jumlah pencairan", value = formatRupiah(bill.disbursementAmount), isMono = true)
                            KeyValueLine(label = "Biaya layanan & admin", value = formatRupiah(bill.serviceAndAdminFee), isMono = true)
                            KeyValueLine(label = "Jumlah pokok", value = formatRupiah(bill.principalAmount), isMono = true, bold = true)
                            KeyValueLine(label = "Jatuh Tempo", value = bill.dueDateDisplay, bold = true)
                        }

                        DashedDivider()

                        // METODE PELUNASAN
                        Text(
                            text = "METODE PELUNASAN",
                            style = MaterialTheme.typography.labelSmall.copy(
                                fontWeight = FontWeight.Bold,
                                letterSpacing = 0.8.sp,
                            ),
                            color = MaterialTheme.colorScheme.primary,
                        )
                        Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                            KeyValueLine(label = "Penerima", value = bill.beneficiaryName, bold = true)
                            KeyValueLine(label = "Bank", value = bill.paymentBank)
                            KeyValueLine(label = "Kode VA", value = bill.virtualAccountCode, isMono = true)
                            KeyValueLine(
                                label = "Jumlah total",
                                value = formatRupiah(bill.totalAmount),
                                isMono = true,
                                bold = true,
                                valueColor = MaterialTheme.colorScheme.primary,
                            )
                        }
                    }
                }
            }
        }

        // Action Buttons
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp),
            ) {
                Button(
                    onClick = onShare,
                    shape = RoundedCornerShape(14.dp),
                    modifier = Modifier
                        .weight(1f)
                        .height(48.dp)
                        .testTag("receipt_share_button"),
                ) {
                    Icon(
                        imageVector = Icons.Filled.Share,
                        contentDescription = null,
                        modifier = Modifier.size(18.dp),
                    )
                    Spacer(Modifier.width(8.dp))
                    Text("Bagikan Struk", maxLines = 1)
                }
                OutlinedButton(
                    onClick = onCopySummaryText,
                    shape = RoundedCornerShape(14.dp),
                    modifier = Modifier
                        .weight(1f)
                        .height(48.dp)
                        .testTag("receipt_copy_button"),
                ) {
                    Icon(
                        imageVector = Icons.Filled.ContentCopy,
                        contentDescription = null,
                        modifier = Modifier.size(18.dp),
                    )
                    Spacer(Modifier.width(8.dp))
                    Text("Salin Teks", maxLines = 1)
                }
            }
        }

        // Timeline Card
        item {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(24.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(18.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp),
                ) {
                    SectionHeader(title = stringResource(R.string.section_timeline_title))

                    TimelineStep(
                        title = "Pencairan Dana",
                        subtitle = "${bill.disbursementDateDisplay} • ${formatRupiah(bill.disbursementAmount)} ke ${bill.userBank}",
                        completed = true,
                        showLine = true,
                    )
                    TimelineStep(
                        title = "Jatuh Tempo Pelunasan",
                        subtitle = "${bill.dueDateDisplay} • Tenor ${bill.tenorDays} hari • Pokok ${formatRupiah(bill.principalAmount)}",
                        completed = false,
                        highlighted = true,
                        showLine = true,
                    )
                    TimelineStep(
                        title = "Menunggu Pelunasan",
                        subtitle = "Bayar melalui Permata VA ${bill.formattedVaSpaced}",
                        completed = false,
                        showLine = false,
                    )
                }
            }
        }

        // Transparency Info Card
        item {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(16.dp))
                    .background(MaterialTheme.colorScheme.surfaceContainerHigh)
                    .padding(14.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    Icon(
                        imageVector = Icons.Filled.Info,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.size(18.dp),
                    )
                    Text(
                        text = "Catatan Data Tagihan",
                        style = MaterialTheme.typography.titleSmall,
                        color = MaterialTheme.colorScheme.onSurface,
                    )
                }
                Text(
                    text = stringResource(R.string.note_amount_verified),
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
        }
    }
}

@Composable
private fun TimelineStep(
    title: String,
    subtitle: String,
    completed: Boolean,
    showLine: Boolean,
    highlighted: Boolean = false,
) {
    val ext = DanaCashColors.extended
    val dotColor = when {
        completed -> ext.paidInk
        highlighted -> ext.urgentInk
        else -> MaterialTheme.colorScheme.outline
    }

    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Box(
                modifier = Modifier
                    .size(24.dp)
                    .clip(CircleShape)
                    .background(
                        when {
                            completed -> ext.paidBg
                            highlighted -> ext.urgentBg
                            else -> MaterialTheme.colorScheme.surfaceVariant
                        }
                    ),
                contentAlignment = Alignment.Center,
            ) {
                Icon(
                    imageVector = if (completed) Icons.Filled.CheckCircle else Icons.Filled.Schedule,
                    contentDescription = null,
                    tint = dotColor,
                    modifier = Modifier.size(15.dp),
                )
            }
            if (showLine) {
                Box(
                    modifier = Modifier
                        .width(2.dp)
                        .height(34.dp)
                        .background(
                            if (completed) ext.paidInk.copy(alpha = 0.45f)
                            else MaterialTheme.colorScheme.outlineVariant
                        )
                )
            }
        }
        Column(
            modifier = Modifier
                .weight(1f)
                .padding(bottom = if (showLine) 8.dp else 0.dp),
        ) {
            Text(
                text = title,
                style = MaterialTheme.typography.titleSmall,
                color = MaterialTheme.colorScheme.onSurface,
            )
            Text(
                text = subtitle,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }
    }
}
