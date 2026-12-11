package org.siloserver.silo.tv.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.tv.material3.Icon
import androidx.tv.material3.Text
import org.siloserver.silo.common.R as CommonR

/** The pill's fill. White text on it is 7.1:1. */
private val WatchedPillFill = Color(0xFF166534)

/**
 * A labelled "Watched" pill for poster and episode artwork: a check and the
 * word, white on dark green, with a white edge that holds against bright art.
 * [scale] follows the card's overlay scale so it grows with larger cards.
 */
@Composable
fun TvWatchedPill(modifier: Modifier = Modifier, scale: Float = 1f) {
    val label = stringResource(CommonR.string.shell_card_watched)
    Row(
        modifier = modifier
            .clip(CircleShape)
            .background(WatchedPillFill)
            .border(1.5.dp * scale, Color.White, CircleShape)
            .padding(start = 6.dp * scale, end = 9.dp * scale, top = 3.dp * scale, bottom = 3.dp * scale)
            .semantics(mergeDescendants = true) { contentDescription = label },
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(3.dp * scale),
    ) {
        Icon(
            imageVector = Icons.Default.Check,
            contentDescription = null,
            tint = Color.White,
            modifier = Modifier.size(16.dp * scale),
        )
        Text(
            text = label,
            color = Color.White,
            // The TV text floor; see TvTypographyReadabilityTest.
            fontSize = 14.sp * scale,
            lineHeight = 16.sp * scale,
            fontWeight = FontWeight.Bold,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
        )
    }
}
