package org.siloserver.silo.tv.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.tv.material3.MaterialTheme
import androidx.tv.material3.Text

/** A text tile's fill: white text on it is 16:1. */
val TvTextTileFill = Color(0xFF1C1C21)

/**
 * What a card shows in place of its artwork when text-only cards are on: the
 * title and a supporting line on a plain tile, in Continue Watching's type.
 * [topInset] keeps the text clear of a corner pill such as "Watched".
 */
@Composable
fun TvTextCardContent(
    title: String,
    subtitle: String?,
    modifier: Modifier = Modifier,
    topInset: Dp = 10.dp,
    bottomInset: Dp = 10.dp,
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .background(TvTextTileFill)
            .padding(start = 14.dp, end = 14.dp, top = topInset, bottom = bottomInset),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.Start,
    ) {
        Text(
            text = title,
            style = MaterialTheme.typography.headlineSmall,
            color = Color.White,
            maxLines = 2,
            overflow = TextOverflow.Ellipsis,
        )
        if (!subtitle.isNullOrBlank()) {
            Text(
                text = subtitle,
                style = MaterialTheme.typography.bodySmall,
                color = Color.White.copy(alpha = 0.8f),
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
                modifier = Modifier.padding(top = 3.dp),
            )
        }
    }
}
