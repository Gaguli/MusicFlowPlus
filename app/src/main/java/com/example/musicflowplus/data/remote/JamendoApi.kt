package com.example.musicflowplus.data.remote

import retrofit2.http.GET
import retrofit2.http.Query

interface JamendoApi {
    @GET("tracks/")
    suspend fun searchTracks(
        @Query("client_id") clientId: String,
        @Query("format") format: String = "json",
        @Query("namesearch") query: String,
        @Query("limit") limit: Int = 25,
        @Query("audioformat") audioFormat: String = "mp32"
    ): JamendoTracksResponse
}
