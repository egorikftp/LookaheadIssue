package org.example.project

import androidx.compose.animation.ExperimentalSharedTransitionApi
import androidx.compose.animation.animateBounds
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.asPaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.LookaheadScope
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import org.example.project.CatalogModel.Header
import org.example.project.CatalogModel.Section
import org.jetbrains.compose.ui.tooling.preview.Preview

@OptIn(ExperimentalSharedTransitionApi::class)
@Composable
@Preview
fun App() {
    MaterialTheme {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .systemBarsPadding()
        ) {
            LookaheadScope {
                LazyVerticalGrid(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(horizontal = 16.dp),
                    columns = GridCells.Adaptive(360.dp),
                    contentPadding = WindowInsets.navigationBars.asPaddingValues(),
                    verticalArrangement = Arrangement.spacedBy(4.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    items(
                        items = catalogData,
                        span = {
                            when (it) {
                                is Header -> GridItemSpan(maxLineSpan)
                                is Section -> GridItemSpan(1)
                            }
                        },
                    ) {
                        when (it) {
                            is Header -> {
                                Text(
                                    modifier = Modifier
                                        .padding(top = 16.dp)
                                        .animateItem(),
                                    fontWeight = FontWeight.Bold,
                                    text = it.name,
                                )
                            }

                            is Section -> {
                                CatalogItem(
                                    modifier = Modifier
                                        .animateItem()
                                        .animateBounds(this@LookaheadScope),
                                    name = it.name,
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}


@Composable
private fun CatalogItem(
    name: String,
    modifier: Modifier = Modifier,
    onClick: () -> Unit = {},
) {
    Card(modifier = modifier, onClick = onClick) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(start = 16.dp, top = 8.dp, bottom = 8.dp, end = 8.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Text(text = name, maxLines = 1)
        }
    }
}


sealed interface CatalogModel {
    data class Header(val name: String) : CatalogModel
    data class Section(val name: String) : CatalogModel
}

val catalogData = listOf(
    Header("Group 1"),
    Section(name = "Item 1"),
    Section(name = "Item 2"),
    Section(name = "Item 3"),
    Section(name = "Item 4"),
    Section(name = "Item 5"),

    Header("Group 2"),
    Section(name = "Item 1"),
    Section(name = "Item 2"),
    Section(name = "Item 3"),
    Section(name = "Item 4"),
    Section(name = "Item 5"),

    Header("Group 3"),
    Section(name = "Item 1"),
    Section(name = "Item 2"),
    Section(name = "Item 3"),
    Section(name = "Item 4"),
    Section(name = "Item 5"),
)
