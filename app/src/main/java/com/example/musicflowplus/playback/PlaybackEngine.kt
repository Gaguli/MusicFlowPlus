package com.example.musicflowplus.playback

import android.content.Context
import androidx.media3.exoplayer.ExoPlayer

object PlaybackEngine {
    @Volatile private var player: ExoPlayer? = null

    fun getPlayer(context: Context): ExoPlayer = synchronized(this) {
        player ?: ExoPlayer.Builder(context.applicationContext).build().also { player = it }
    }
}
