package com.alto.katalogkursus.di

import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import com.alto.katalogkursus.data.auth.InMemoryTokenStore
import com.alto.katalogkursus.data.auth.TokenStore

/**
 * Created by IntelliJ IDEA.
 * Project : android-kotlin-training
 * User: hendisantika
 * Email: hendisantika@gmail.com
 * Telegram : @hendisantika34
 * Link : s.id/hendisantika
 * Date: 23/12/26
 * Time: 03.22
 */

@Module
@InstallIn(SingletonComponent::class)
abstract class AuthModule {

    /** Sesi 5: ganti dengan penyimpanan terenkripsi cukup di binding ini. */
    @Binds
    abstract fun bindTokenStore(impl: InMemoryTokenStore): TokenStore
}