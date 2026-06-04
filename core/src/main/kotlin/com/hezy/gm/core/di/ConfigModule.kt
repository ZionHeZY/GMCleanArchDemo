package com.hezy.gm.core.di

import com.hezy.gm.core.config.AppConfigImpl
import com.hezy.gm.model.config.AppConfig
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object ConfigModule {

    @Provides
    @Singleton
    fun provideAppConfig(): AppConfig = AppConfigImpl()
}
