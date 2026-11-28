package com.example.musicflowplus.data.remote

import com.google.gson.annotations.SerializedName

data class MusicSearchResponse(
    @SerializedName("results") val results: List<MusicTrackDto> = emptyList()
)

data class MusicTrackDto(
    @SerializedName("trackId") val trackId: Long? = null,
    @SerializedName("trackName") val trackName: String? = null,
    @SerializedName("artistName") val artistName: String? = null,
    @SerializedName("trackTimeMillis") val duration: Long? = null,
    @SerializedName("previewUrl") val audioUrl: String? = null,
    @SerializedName("artworkUrl100") val imageUrl: String? = null
)
