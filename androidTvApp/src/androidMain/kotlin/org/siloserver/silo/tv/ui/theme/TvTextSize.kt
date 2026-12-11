package org.siloserver.silo.tv.ui.theme

import android.content.SharedPreferences
import androidx.annotation.StringRes
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import org.siloserver.silo.common.R as CommonR

/**
 * The TV interface's text size, on top of the system font scale. The names
 * match the server's `ui.text_scale` choices, but the value is kept on this
 * device: a size that suits a TV across the room may not suit a phone.
 */
enum class TvTextSize(val raw: String, val scale: Float, @StringRes val label: Int) {
    Default("default", 1f, CommonR.string.settingsManifest_ui_text_scale_option_default),
    Large("large", 1.2f, CommonR.string.settingsManifest_ui_text_scale_option_large),
    ExtraLarge("x-large", 1.4f, CommonR.string.settingsManifest_ui_text_scale_option_x_large),
    ;

    companion object {
        fun fromRaw(raw: String?): TvTextSize = entries.firstOrNull { it.raw == raw } ?: Default
    }
}

/** Device-local store for [TvTextSize]. Never synced with the server. */
class TvTextSizeStore(private val prefs: SharedPreferences) {
    private val _size = MutableStateFlow(TvTextSize.fromRaw(prefs.getString(KEY, null)))
    val size: StateFlow<TvTextSize> = _size.asStateFlow()

    fun set(value: TvTextSize) {
        prefs.edit().putString(KEY, value.raw).apply()
        _size.value = value
    }

    companion object {
        const val PREFS_NAME = "silo_tv_display"
        private const val KEY = "text_size"
    }
}
