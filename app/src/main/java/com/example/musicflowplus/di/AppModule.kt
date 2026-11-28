package com.example.musicflowplus.di

import android.content.Context
import androidx.room.Room
import com.example.musicflowplus.data.local.MediaStoreTrackReader
import com.example.musicflowplus.data.local.MusicFlowDatabase
import com.example.musicflowplus.data.local.TrackDao
import com.example.musicflowplus.data.remote.MusicSearchApi
import com.example.musicflowplus.data.repository.HistoryRepositoryImpl
import com.example.musicflowplus.data.repository.TrackRepositoryImpl
import com.example.musicflowplus.domain.repository.HistoryRepository
import com.example.musicflowplus.domain.repository.TrackRepository
import com.example.musicflowplus.domain.usecase.AddFavoriteTrackUseCase
import com.example.musicflowplus.domain.usecase.AddHistoryEntryUseCase
import com.example.musicflowplus.domain.usecase.ClearHistoryUseCase
import com.example.musicflowplus.domain.usecase.DeleteFavoriteTrackUseCase
import com.example.musicflowplus.domain.usecase.DeleteHistoryEntryUseCase
import com.example.musicflowplus.domain.usecase.GetFavoriteTracksUseCase
import com.example.musicflowplus.domain.usecase.GetHistoryEntriesUseCase
import com.example.musicflowplus.domain.usecase.SearchHistoryUseCase
import com.example.musicflowplus.domain.usecase.SearchOnlineTracksUseCase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

@Module
@InstallIn(SingletonComponent::class)
object AppModule {
    @Provides @Singleton
    fun provideDatabase(@ApplicationContext context: Context): MusicFlowDatabase =
        Room.databaseBuilder(context, MusicFlowDatabase::class.java, "musicflow_database")
            .addMigrations(MusicFlowDatabase.MIGRATION_1_2)
            .build()

    @Provides fun provideTrackDao(database: MusicFlowDatabase): TrackDao = database.trackDao()
    @Provides fun provideMediaStoreReader(): MediaStoreTrackReader = MediaStoreTrackReader()

    @Provides @Singleton
    fun provideMusicSearchApi(): MusicSearchApi = Retrofit.Builder()
        .baseUrl("https://itunes.apple.com/")
        .addConverterFactory(GsonConverterFactory.create())
        .build()
        .create(MusicSearchApi::class.java)

    @Provides fun provideTrackRepository(dao: TrackDao): TrackRepository = TrackRepositoryImpl(dao)
    @Provides fun provideHistoryRepository(dao: TrackDao): HistoryRepository = HistoryRepositoryImpl(dao)
    @Provides    fun provideSearchOnlineTracksUseCase(api: MusicSearchApi) = SearchOnlineTracksUseCase(api)
    @Provides fun provideSearchHistoryUseCase() = SearchHistoryUseCase()
    @Provides fun provideGetFavorites(repo: TrackRepository) = GetFavoriteTracksUseCase(repo)
    @Provides fun provideAddFavorite(repo: TrackRepository) = AddFavoriteTrackUseCase(repo)
    @Provides fun provideDeleteFavorite(repo: TrackRepository) = DeleteFavoriteTrackUseCase(repo)
    @Provides fun provideAddHistory(repo: HistoryRepository) = AddHistoryEntryUseCase(repo)
    @Provides fun provideGetHistory(repo: HistoryRepository) = GetHistoryEntriesUseCase(repo)
    @Provides fun provideDeleteHistory(repo: HistoryRepository) = DeleteHistoryEntryUseCase(repo)
    @Provides fun provideClearHistory(repo: HistoryRepository) = ClearHistoryUseCase(repo)
}
