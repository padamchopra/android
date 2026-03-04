package me.padamchopra.android.composables

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Share
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.PreviewLightDark
import me.padamchopra.android.design.theme.AppTheme

/**
 * A card displaying token position information including PnL.
 * The share button is only visible when the wallet is owned (not a watched wallet).
 *
 * @param tokenName The name of the token
 * @param tokenSymbol The symbol of the token (e.g., "SOL", "JUP")
 * @param balance The token balance amount
 * @param balanceUsd The balance value in USD
 * @param pnl The profit/loss amount
 * @param pnlPercent The profit/loss percentage
 * @param isWalletOwned Whether the current wallet is owned by the user (not a watched wallet)
 * @param onShareClick Callback when the share button is clicked
 * @param modifier Modifier for the card
 */
@Composable
fun TokenPositionCard(
    tokenName: String,
    tokenSymbol: String,
    balance: String,
    balanceUsd: String,
    pnl: String,
    pnlPercent: String,
    isWalletOwned: Boolean,
    onShareClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val isPnlPositive = pnl.startsWith("+") || (!pnl.startsWith("-") && pnl.toDoubleOrNull()?.let { it > 0 } == true)
    val pnlColor = if (isPnlPositive) Color(0xFF22C55E) else Color(0xFFEF4444)

    Column(
        modifier = modifier
            .fillMaxWidth()
            .clip(MaterialTheme.shapes.medium)
            .background(MaterialTheme.colorScheme.surfaceContainer)
            .padding(AppTheme.sizes.padding16),
        verticalArrangement = Arrangement.spacedBy(AppTheme.sizes.padding12)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column {
                Text(
                    text = tokenName,
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Text(
                    text = tokenSymbol,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            // Only show share button if wallet is owned (not a watched wallet)
            if (isWalletOwned) {
                IconButton(onClick = onShareClick) {
                    Icon(
                        imageVector = Icons.Default.Share,
                        contentDescription = "Share PnL",
                        modifier = Modifier.size(AppTheme.sizes.icon24),
                        tint = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.Bottom
        ) {
            Column {
                Text(
                    text = balance,
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Text(
                    text = balanceUsd,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            Column(horizontalAlignment = Alignment.End) {
                Text(
                    text = pnl,
                    style = MaterialTheme.typography.bodyLarge,
                    color = pnlColor
                )
                Text(
                    text = pnlPercent,
                    style = MaterialTheme.typography.bodySmall,
                    color = pnlColor
                )
            }
        }
    }
}

@PreviewLightDark
@Composable
private fun Preview_TokenPositionCard_OwnedWallet() {
    AppTheme {
        TokenPositionCard(
            tokenName = "Jupiter",
            tokenSymbol = "JUP",
            balance = "1,234.56",
            balanceUsd = "$987.65",
            pnl = "+$123.45",
            pnlPercent = "+14.28%",
            isWalletOwned = true,
            onShareClick = {}
        )
    }
}

@PreviewLightDark
@Composable
private fun Preview_TokenPositionCard_WatchedWallet() {
    AppTheme {
        TokenPositionCard(
            tokenName = "Solana",
            tokenSymbol = "SOL",
            balance = "10.5",
            balanceUsd = "$1,575.00",
            pnl = "-$50.00",
            pnlPercent = "-3.08%",
            isWalletOwned = false, // Watched wallet - no share button
            onShareClick = {}
        )
    }
}
