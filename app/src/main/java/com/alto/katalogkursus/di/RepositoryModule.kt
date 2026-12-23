package com.alto.katalogkursus.di

import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import com.alto.katalogkursus.data.repository.ArtikelRepositoryImpl
import com.alto.katalogkursus.data.repository.AuthRepositoryImpl
import com.alto.katalogkursus.data.repository.KursusRepositoryImpl
import com.alto.katalogkursus.domain.repository.ArtikelRepository
import com.alto.katalogkursus.domain.repository.AuthRepository
import com.alto.katalogkursus.domain.repository.KursusRepository
import javax.inject.Singleton

/**
 * Created by IntelliJ IDEA.
 * Project : android-kotlin-training
 * User: hendisantika
 * Email: hendisantika@gmail.com
 * Telegram : @hendisantika34
 * Link : s.id/hendisantika
 * Date: 22/12/26
 * Time: 06.10
 */

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {

    /** Sesi 2: FakeKursusRepository → Sesi 3: data dari REST API. Hanya baris ini yang berubah. */
    @Binds
    @Singleton
    abstract fun bindKursusRepository(impl: KursusRepositoryImpl): KursusRepository

    @Binds
    @Singleton
    abstract fun bindAuthRepository(impl: AuthRepositoryImpl): AuthRepository

    @Binds
    @Singleton
    abstract fun bindArtikelRepository(impl: ArtikelRepositoryImpl): ArtikelRepository
}