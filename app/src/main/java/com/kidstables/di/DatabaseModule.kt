package com.kidstables.di

import android.content.Context
import androidx.room.Room
import com.kidstables.data.local.database.KidsTablesDatabase
import com.kidstables.data.local.database.dao.AchievementDao
import com.kidstables.data.local.database.dao.ChallengeDao
import com.kidstables.data.local.database.dao.EconomyDao
import com.kidstables.data.local.database.dao.GameDao
import com.kidstables.data.local.database.dao.ProfileDao
import com.kidstables.data.local.database.dao.StatsDao
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext context: Context): KidsTablesDatabase =
        Room.databaseBuilder(context, KidsTablesDatabase::class.java, "kidstables.db")
            .fallbackToDestructiveMigration()
            .build()

    @Provides fun provideGameDao(db: KidsTablesDatabase): GameDao = db.gameDao()
    @Provides fun provideStatsDao(db: KidsTablesDatabase): StatsDao = db.statsDao()
    @Provides fun provideAchievementDao(db: KidsTablesDatabase): AchievementDao = db.achievementDao()
    @Provides fun provideChallengeDao(db: KidsTablesDatabase): ChallengeDao = db.challengeDao()
    @Provides fun provideEconomyDao(db: KidsTablesDatabase): EconomyDao = db.economyDao()
    @Provides fun provideProfileDao(db: KidsTablesDatabase): ProfileDao = db.profileDao()
}
