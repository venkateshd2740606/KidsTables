package com.kidstables.di

import com.kidstables.data.repository.ChallengeRepositoryImpl
import com.kidstables.data.repository.GameRepositoryImpl
import com.kidstables.data.repository.PreferencesRepositoryImpl
import com.kidstables.data.repository.ProgressionRepositoryImpl
import com.kidstables.domain.repository.ChallengeRepository
import com.kidstables.domain.repository.GameRepository
import com.kidstables.domain.repository.PreferencesRepository
import com.kidstables.domain.repository.ProgressionRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {
    @Binds @Singleton abstract fun bindGameRepository(impl: GameRepositoryImpl): GameRepository
    @Binds @Singleton abstract fun bindChallengeRepository(impl: ChallengeRepositoryImpl): ChallengeRepository
    @Binds @Singleton abstract fun bindProgressionRepository(impl: ProgressionRepositoryImpl): ProgressionRepository
    @Binds @Singleton abstract fun bindPreferencesRepository(impl: PreferencesRepositoryImpl): PreferencesRepository
}
