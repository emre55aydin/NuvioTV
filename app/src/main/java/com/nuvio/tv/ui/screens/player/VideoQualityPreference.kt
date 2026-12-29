package com.nuvio.tv.ui.screens.player

import android.content.Context
import androidx.media3.common.util.UnstableApi
import androidx.media3.exoplayer.trackselection.DefaultTrackSelector
import androidx.media3.exoplayer.trackselection.ExoTrackSelection

/** Device-local preferences; kept separate from synced profiles intentionally. */
internal data class VideoQualityPreference(val height: Int = 0, val experimental: Boolean = false) {
    val maxWidth: Int
        get() = when (height) { 720 -> 1280; 1080 -> 1920; 1440 -> 2560; 2160 -> 3840; else -> Int.MAX_VALUE }

    companion object {
        val choices = listOf(0, 720, 1080, 1440, 2160)
        private const val PREFS = "exo_video_quality_test"

        fun read(context: Context): VideoQualityPreference {
            val prefs = context.applicationContext.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
            val height = prefs.getInt("height", 0).takeIf { it in choices } ?: 0
            return VideoQualityPreference(height, prefs.getBoolean("experimental", false))
        }

        fun save(context: Context, value: VideoQualityPreference) {
            context.applicationContext.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
                .edit().putInt("height", value.height).putBoolean("experimental", value.experimental).apply()
        }
    }
}

@UnstableApi
internal open class QualityTrackSelector(
    context: Context,
    factory: ExoTrackSelection.Factory
) : DefaultTrackSelector(context, factory) {
    fun refreshVideoQuality() = invalidate()
}
