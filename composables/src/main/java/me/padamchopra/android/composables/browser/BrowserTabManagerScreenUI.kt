package me.padamchopra.android.composables.browser

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.PreviewLightDark
import androidx.compose.ui.unit.dp
import me.padamchopra.android.design.components.JupSearchBar
import me.padamchopra.android.design.theme.AppTheme

data class BrowserTab(
    val id: String,
    val title: String,
    val site: String
)

@Composable
fun BrowserTabManagerScreenUI(
    tabs: List<BrowserTab>,
    onTabClick: (BrowserTab) -> Unit,
    onTabClose: (BrowserTab) -> Unit,
    modifier: Modifier = Modifier
) {
    var searchQuery by remember { mutableStateOf("") }

    val filteredTabs by remember(tabs, searchQuery) {
        derivedStateOf {
            if (searchQuery.isBlank()) {
                tabs
            } else {
                tabs.filter { tab ->
                    tab.title.contains(searchQuery, ignoreCase = true) ||
                        tab.site.contains(searchQuery, ignoreCase = true)
                }
            }
        }
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        JupSearchBar(
            query = searchQuery,
            onQueryChange = { searchQuery = it },
            placeholder = "Search tabs",
            modifier = Modifier
                .fillMaxWidth()
                .padding(AppTheme.sizes.padding16)
        )

        if (filteredTabs.isEmpty()) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .weight(1f),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = if (searchQuery.isNotBlank()) "No tabs match your search" else "No tabs open",
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        } else {
            LazyVerticalGrid(
                columns = GridCells.Fixed(2),
                modifier = Modifier
                    .fillMaxSize()
                    .weight(1f),
                contentPadding = PaddingValues(AppTheme.sizes.padding16),
                horizontalArrangement = Arrangement.spacedBy(AppTheme.sizes.padding12),
                verticalArrangement = Arrangement.spacedBy(AppTheme.sizes.padding12)
            ) {
                items(filteredTabs, key = { it.id }) { tab ->
                    BrowserTabItem(
                        tab = tab,
                        onClick = { onTabClick(tab) },
                        onClose = { onTabClose(tab) }
                    )
                }
            }
        }
    }
}

@Composable
private fun BrowserTabItem(
    tab: BrowserTab,
    onClick: () -> Unit,
    onClose: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .clip(MaterialTheme.shapes.medium)
            .background(MaterialTheme.colorScheme.surfaceContainer)
            .clickable(onClick = onClick)
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .aspectRatio(16f / 10f)
                .background(MaterialTheme.colorScheme.surfaceContainerHigh),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = tab.title.take(1).uppercase(),
                style = MaterialTheme.typography.headlineLarge,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(
                    start = AppTheme.sizes.padding12,
                    end = AppTheme.sizes.padding4,
                    top = AppTheme.sizes.padding8,
                    bottom = AppTheme.sizes.padding8
                ),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(
                modifier = Modifier.weight(1f)
            ) {
                Text(
                    text = tab.title,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurface,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )

                Spacer(modifier = Modifier.height(2.dp))

                Text(
                    text = tab.site,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }

            IconButton(
                onClick = onClose,
                modifier = Modifier.size(32.dp)
            ) {
                Icon(
                    imageVector = Icons.Default.Close,
                    contentDescription = "Close tab",
                    tint = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.size(18.dp)
                )
            }
        }
    }
}

@PreviewLightDark
@Composable
private fun Preview_BrowserTabManagerScreenUI() {
    val sampleTabs = listOf(
        BrowserTab("1", "Jupiter Exchange", "jup.ag"),
        BrowserTab("2", "Google Search", "google.com"),
        BrowserTab("3", "GitHub - Code Hosting", "github.com"),
        BrowserTab("4", "Stack Overflow", "stackoverflow.com"),
        BrowserTab("5", "Android Developers", "developer.android.com"),
        BrowserTab("6", "Kotlin Language", "kotlinlang.org")
    )

    AppTheme {
        BrowserTabManagerScreenUI(
            tabs = sampleTabs,
            onTabClick = {},
            onTabClose = {}
        )
    }
}

@PreviewLightDark
@Composable
private fun Preview_BrowserTabManagerScreenUI_Empty() {
    AppTheme {
        BrowserTabManagerScreenUI(
            tabs = emptyList(),
            onTabClick = {},
            onTabClose = {}
        )
    }
}
