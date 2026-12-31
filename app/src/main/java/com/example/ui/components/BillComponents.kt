package com.example.ui.components

import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.ContentCopy
import androidx.compose.material.icons.filled.Schedule
import androidx.compose.material.icons.filled.WarningAmber
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.data.BillSummary
import com.example.data.formatDueCountdownLabel
import com.example.data.formatRupiah
import com.example.ui.theme.DanaCashColors
import com.example.ui.theme.GoldAccent
import com.example.ui.theme.GoldOnAccent
import com.example.ui.theme.JetBrainsMono
import com.example.ui.theme.VioletDeep
import com.example.ui.theme.VioletMid
import com.example.ui.theme.VioletStart

@Composable
fun DanaCashHeroCard(
    bill: BillSummary,
    daysUntilDue: Int,
    onCopyVaClick: () -> Unit,
    onGuideClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val cardShape = RoundedCornerShape(26.dp)
    Box(
        modifier = modifier
            .fillMaxWidth()
            .clip(cardShape)
            .background(
                brush = Brush.linearGradient(
                    colors = listOf(VioletStart, VioletMid, VioletDeep),
                    start = Offset(0f, 0f),
                    end = Offset(900f, 800f),
                )
            )
            .border(
                width = 1.dp,
                color = Color.White.copy(alpha = 0.22f),
                shape = cardShape,
            )
    ) {
        // Subtle decorative gold coin arc inspired by the Dana Cash logo
        Canvas(
            modifier = Modifier
                .matchParentSize()
        ) {
            val arcRadius = size.height * 0.65f
            val centerOffset = Offset(size.width * 0.94f, size.height * 0.18f)
            drawCircle(
                brush = Brush.radialGradient(
                    colors = listOf(
                        GoldAccent.copy(alpha = 0.24f),
                        GoldAccent.copy(alpha = 0.04f),
                        Color.Transparent,
                    ),
                    center = centerOffset,
                    radius = arcRadius * 1.1f,
                ),
                radius = arcRadius * 1.1f,
                center = centerOffset,
            )
            drawCircle(
                color = GoldAccent.copy(alpha = 0.18f),
                radius = arcRadius * 0.68f,
                center = centerOffset,
                style = Stroke(width = 3.dp.toPx(), cap = StrokeCap.Round),
            )
            drawCircle(
                color = Color.White.copy(alpha = 0.08f),
                radius = size.height * 0.48f,
                center = Offset(size.width * 0.08f, size.height * 1.05f),
            )
        }

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
        ) {
            // Top Brand & Status row
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                ) {
                    Image(
                        painter = painterResource(id = R.drawable.dana_cash_logo),
                        contentDescription = stringResource(R.string.cd_brand_logo),
                        contentScale = ContentScale.Crop,
                        modifier = Modifier
                            .size(40.dp)
                            .clip(RoundedCornerShape(12.dp))
                            .border(
                                width = 1.dp,
                                color = Color.White.copy(alpha = 0.35f),
                                shape = RoundedCornerShape(12.dp),
                            ),
                    )
                    Column {
                        Text(
                            text = bill.brandName,
                            style = MaterialTheme.typography.titleMedium.copy(
                                fontWeight = FontWeight.Bold,
                                letterSpacing = 0.6.sp,
                            ),
                            color = Color.White,
                        )
                        Text(
                            text = "ID: ${bill.userId}",
                            style = MaterialTheme.typography.labelSmall.copy(
                                fontFamily = JetBrainsMono,
                                letterSpacing = 0.5.sp,
                            ),
                            color = Color.White.copy(alpha = 0.85f),
                        )
                    }
                }

                HeroStatusBadge(daysUntilDue = daysUntilDue)
            }

            // Total Amount section
            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                Text(
                    text = stringResource(R.string.label_total_bill),
                    style = MaterialTheme.typography.labelMedium,
                    color = Color.White.copy(alpha = 0.86f),
                )
                Text(
                    text = formatRupiah(bill.totalAmount),
                    style = MaterialTheme.typography.displaySmall.copy(
                        fontFamily = JetBrainsMono,
                        fontSize = 32.sp,
                        fontWeight = FontWeight.Bold,
                        fontFeatureSettings = "tnum",
                        letterSpacing = (-0.5).sp,
                    ),
                    color = Color.White,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                )
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                ) {
                    Icon(
                        imageVector = Icons.Filled.Schedule,
                        contentDescription = null,
                        tint = GoldAccent,
                        modifier = Modifier.size(16.dp),
                    )
                    Text(
                        text = "${stringResource(R.string.label_due_date)}: ${bill.dueDateDisplay}",
                        style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Medium),
                        color = Color.White.copy(alpha = 0.94f),
                    )
                }
            }

            // Primary CTAs
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp),
            ) {
                Button(
                    onClick = onCopyVaClick,
                    shape = RoundedCornerShape(14.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = GoldAccent,
                        contentColor = GoldOnAccent,
                    ),
                    contentPadding = PaddingValues(horizontal = 16.dp, vertical = 12.dp),
                    modifier = Modifier
                        .weight(1f)
                        .height(48.dp)
                        .testTag("hero_copy_va_button"),
                ) {
                    Icon(
                        imageVector = Icons.Filled.ContentCopy,
                        contentDescription = null,
                        modifier = Modifier.size(18.dp),
                    )
                    Spacer(Modifier.width(8.dp))
                    Text(
                        text = stringResource(R.string.action_copy_va),
                        style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold),
                        maxLines = 1,
                    )
                }

                Surface(
                    onClick = onGuideClick,
                    shape = RoundedCornerShape(14.dp),
                    color = Color.White.copy(alpha = 0.16f),
                    border = androidx.compose.foundation.BorderStroke(
                        width = 1.dp,
                        color = Color.White.copy(alpha = 0.30f),
                    ),
                    modifier = Modifier
                        .height(48.dp)
                        .testTag("hero_guide_button"),
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 14.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                    ) {
                        Text(
                            text = stringResource(R.string.action_pay_guide),
                            style = MaterialTheme.typography.labelLarge,
                            color = Color.White,
                            maxLines = 1,
                        )
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                            contentDescription = null,
                            tint = Color.White,
                            modifier = Modifier.size(16.dp),
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun HeroStatusBadge(daysUntilDue: Int) {
    val bgColor = when {
        daysUntilDue < 0 -> Color(0xFFBE123C).copy(alpha = 0.90f)
        daysUntilDue <= 2 -> GoldAccent
        else -> Color.White.copy(alpha = 0.20f)
    }
    val inkColor = when {
        daysUntilDue < 0 -> Color.White
        daysUntilDue <= 2 -> GoldOnAccent
        else -> Color.White
    }
    val label = formatDueCountdownLabel(daysUntilDue)
    val icon = if (daysUntilDue < 0) Icons.Filled.WarningAmber else Icons.Filled.Schedule

    Row(
        modifier = Modifier
            .clip(RoundedCornerShape(50))
            .background(bgColor)
            .padding(horizontal = 10.dp, vertical = 6.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(4.dp),
    ) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            tint = inkColor,
            modifier = Modifier.size(14.dp),
        )
        Text(
            text = label,
            style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
            color = inkColor,
            maxLines = 1,
        )
    }
}

@Composable
fun SemanticStatusChip(
    daysUntilDue: Int,
    modifier: Modifier = Modifier,
) {
    val ext = DanaCashColors.extended
    val (bg, ink, icon, label) = if (daysUntilDue < 0) {
        StatusTuple(ext.overdueBg, ext.overdueInk, Icons.Filled.WarningAmber, formatDueCountdownLabel(daysUntilDue))
    } else {
        StatusTuple(ext.urgentBg, ext.urgentInk, Icons.Filled.Schedule, formatDueCountdownLabel(daysUntilDue))
    }

    Row(
        modifier = modifier
            .clip(RoundedCornerShape(50))
            .background(bg)
            .padding(horizontal = 10.dp, vertical = 5.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(5.dp),
    ) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            tint = ink,
            modifier = Modifier.size(14.dp),
        )
        Text(
            text = label,
            style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
            color = ink,
        )
    }
}

private data class StatusTuple(
    val bg: Color,
    val ink: Color,
    val icon: ImageVector,
    val label: String,
)

@Composable
fun SectionHeader(
    title: String,
    modifier: Modifier = Modifier,
    subtitle: String? = null,
    trailing: (@Composable () -> Unit)? = null,
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween,
    ) {
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = title,
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onSurface,
            )
            if (subtitle != null) {
                Text(
                    text = subtitle,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
        }
        if (trailing != null) {
            trailing()
        }
    }
}

@Composable
fun BreakdownStackedBar(
    disbursementRatio: Float,
    modifier: Modifier = Modifier,
) {
    val ext = DanaCashColors.extended
    val animatedRatio by animateFloatAsState(
        targetValue = disbursementRatio.coerceIn(0f, 1f),
        animationSpec = spring(stiffness = Spring.StiffnessMediumLow),
        label = "disbursementRatio",
    )
    val trackBg = MaterialTheme.colorScheme.surfaceVariant
    Canvas(
        modifier = modifier
            .fillMaxWidth()
            .height(14.dp)
            .clip(RoundedCornerShape(50))
            .semantics { contentDescription = "Proporsi pencairan dan biaya layanan" }
    ) {
        drawRoundRect(
            color = trackBg,
            size = size,
            cornerRadius = CornerRadius(size.height / 2f, size.height / 2f),
        )
        val gap = 3.dp.toPx()
        val firstWidth = (size.width * animatedRatio - gap / 2f).coerceAtLeast(0f)
        if (firstWidth > 0f) {
            drawRoundRect(
                color = ext.principalBar,
                topLeft = Offset.Zero,
                size = Size(firstWidth, size.height),
                cornerRadius = CornerRadius(size.height / 2f, size.height / 2f),
            )
        }
        val secondStart = firstWidth + gap
        val secondWidth = (size.width - secondStart).coerceAtLeast(0f)
        if (secondWidth > 0f) {
            drawRoundRect(
                color = ext.feeBar,
                topLeft = Offset(secondStart, 0f),
                size = Size(secondWidth, size.height),
                cornerRadius = CornerRadius(size.height / 2f, size.height / 2f),
            )
        }
    }
}

@Composable
fun LegendDotLabel(
    color: Color,
    label: String,
    value: String,
    modifier: Modifier = Modifier,
) {
    Row(
        modifier = modifier,
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        Box(
            modifier = Modifier
                .size(10.dp)
                .clip(CircleShape)
                .background(color)
        )
        Column {
            Text(
                text = label,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
            Text(
                text = value,
                style = MaterialTheme.typography.labelLarge.copy(
                    fontFamily = JetBrainsMono,
                    fontFeatureSettings = "tnum",
                ),
                color = MaterialTheme.colorScheme.onSurface,
            )
        }
    }
}

@Composable
fun DashedDivider(
    color: Color = DanaCashColors.extended.subtleDivider,
    modifier: Modifier = Modifier,
) {
    Canvas(
        modifier = modifier
            .fillMaxWidth()
            .height(2.dp)
    ) {
        val effect = PathEffect.dashPathEffect(floatArrayOf(12f, 10f), 0f)
        drawLine(
            color = color,
            start = Offset(0f, size.height / 2f),
            end = Offset(size.width, size.height / 2f),
            strokeWidth = 1.5.dp.toPx(),
            pathEffect = effect,
        )
    }
}

@Composable
fun InfoDetailRow(
    label: String,
    value: String,
    modifier: Modifier = Modifier,
    icon: ImageVector? = null,
    isMono: Boolean = false,
    emphasize: Boolean = false,
    trailingActionIcon: ImageVector? = null,
    trailingActionDesc: String? = null,
    trailingActionTag: String? = null,
    onTrailingAction: (() -> Unit)? = null,
    secondaryActionIcon: ImageVector? = null,
    secondaryActionDesc: String? = null,
    secondaryActionTag: String? = null,
    onSecondaryAction: (() -> Unit)? = null,
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        if (icon != null) {
            Box(
                modifier = Modifier
                    .size(34.dp)
                    .clip(RoundedCornerShape(10.dp))
                    .background(MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.65f)),
                contentAlignment = Alignment.Center,
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.size(18.dp),
                )
            }
            Spacer(Modifier.width(12.dp))
        }

        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = label,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
            Text(
                text = value,
                style = if (isMono) {
                    MaterialTheme.typography.bodyLarge.copy(
                        fontFamily = JetBrainsMono,
                        fontWeight = if (emphasize) FontWeight.Bold else FontWeight.SemiBold,
                        fontFeatureSettings = "tnum",
                    )
                } else {
                    MaterialTheme.typography.bodyLarge.copy(
                        fontWeight = if (emphasize) FontWeight.Bold else FontWeight.SemiBold,
                    )
                },
                color = if (emphasize) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurface,
            )
        }

        if (secondaryActionIcon != null && onSecondaryAction != null) {
            IconButton(
                onClick = onSecondaryAction,
                modifier = if (secondaryActionTag != null) Modifier.testTag(secondaryActionTag) else Modifier,
            ) {
                Icon(
                    imageVector = secondaryActionIcon,
                    contentDescription = secondaryActionDesc,
                    tint = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.size(19.dp),
                )
            }
        }

        if (trailingActionIcon != null && onTrailingAction != null) {
            IconButton(
                onClick = onTrailingAction,
                modifier = if (trailingActionTag != null) Modifier.testTag(trailingActionTag) else Modifier,
            ) {
                Icon(
                    imageVector = trailingActionIcon,
                    contentDescription = trailingActionDesc,
                    tint = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.size(19.dp),
                )
            }
        }
    }
}

@Composable
fun KeyValueLine(
    label: String,
    value: String,
    modifier: Modifier = Modifier,
    isMono: Boolean = false,
    bold: Boolean = false,
    valueColor: Color = MaterialTheme.colorScheme.onSurface,
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(vertical = 5.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.Top,
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.bodyMedium.copy(
                fontWeight = if (bold) FontWeight.SemiBold else FontWeight.Normal,
            ),
            color = if (bold) MaterialTheme.colorScheme.onSurface else MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.weight(0.46f),
        )
        Spacer(Modifier.width(12.dp))
        Text(
            text = value,
            style = if (isMono) {
                MaterialTheme.typography.bodyMedium.copy(
                    fontFamily = JetBrainsMono,
                    fontWeight = if (bold) FontWeight.Bold else FontWeight.SemiBold,
                    fontFeatureSettings = "tnum",
                )
            } else {
                MaterialTheme.typography.bodyMedium.copy(
                    fontWeight = if (bold) FontWeight.Bold else FontWeight.SemiBold,
                )
            },
            color = valueColor,
            textAlign = TextAlign.End,
            modifier = Modifier.weight(0.54f),
        )
    }
}

@Composable
fun QuickActionTile(
    icon: ImageVector,
    label: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    testTag: String,
    containerColor: Color = MaterialTheme.colorScheme.surface,
    contentColor: Color = MaterialTheme.colorScheme.primary,
    borderColor: Color = MaterialTheme.colorScheme.outlineVariant,
) {
    Surface(
        modifier = modifier
            .clip(RoundedCornerShape(18.dp))
            .border(1.dp, borderColor, RoundedCornerShape(18.dp))
            .clickable(onClick = onClick)
            .testTag(testTag),
        color = containerColor,
        shape = RoundedCornerShape(18.dp),
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 14.dp, horizontal = 8.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(6.dp),
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = contentColor,
                modifier = Modifier.size(22.dp),
            )
            Text(
                text = label,
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.onSurface,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
                textAlign = TextAlign.Center,
            )
        }
    }
}
