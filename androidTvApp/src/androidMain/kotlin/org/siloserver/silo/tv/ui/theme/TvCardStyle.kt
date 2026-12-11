package org.siloserver.silo.tv.ui.theme

import android.content.SharedPreferences
import androidx.compose.runtime.compositionLocalOf
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

/**
 * Whether media cards show plain text tiles in place of their artwork.
 * Provided once at the root so each card reads it without a lookup.
 */
val LocalTvTextOnlyCards = compositionLocalOf { false }

/** Whether pages skip their backdrop art and the colour wash taken from it. */
val LocalTvHideBackdrops = compositionLocalOf { false }

/**
 * The width of a text tile: Continue Watching's card, so every text tile is
 * the same 16:9 shape and size wherever it appears.
 */
val TvTextCardWidth = 268.dp

/** Device-local store for card and backdrop display choices. Never synced. */
class TvCardStyleStore(private val prefs: SharedPreferences) {
    private val _textOnly = MutableStateFlow(prefs.getBoolean(KEY_TEXT_ONLY, false))
    val textOnly: StateFlow<Boolean> = _textOnly.asStateFlow()

    private val _hideBackdrops = MutableStateFlow(prefs.getBoolean(KEY_HIDE_BACKDROPS, false))
    val hideBackdrops: StateFlow<Boolean> = _hideBackdrops.asStateFlow()

    fun setTextOnly(value: Boolean) {
        prefs.edit().putBoolean(KEY_TEXT_ONLY, value).apply()
        _textOnly.value = value
    }

    fun setHideBackdrops(value: Boolean) {
        prefs.edit().putBoolean(KEY_HIDE_BACKDROPS, value).apply()
        _hideBackdrops.value = value
    }

    companion object {
        // Shares a file with TvTextSizeStore; the keys differ.
        const val PREFS_NAME = TvTextSizeStore.PREFS_NAME
        private const val KEY_TEXT_ONLY = "text_only_cards"
        private const val KEY_HIDE_BACKDROPS = "hide_backdrops"
    }
}
