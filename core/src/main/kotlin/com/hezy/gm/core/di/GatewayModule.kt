package com.hezy.gm.core.di

import com.hezy.gm.data.local.InMemoryPlayerDataSource
import com.hezy.gm.data.local.InMemoryQuestDataSource
import com.hezy.gm.data.local.InMemorySessionDataSource
import com.hezy.gm.data.remote.DiceRandomSource
import com.hezy.gm.data.remote.PostRemoteDataSource
import com.hezy.gm.domain.impl.DiceGatewayImpl
import com.hezy.gm.domain.impl.PlayerGatewayImpl
import com.hezy.gm.domain.impl.PostGatewayImpl
import com.hezy.gm.domain.impl.QuestGatewayImpl
import com.hezy.gm.domain.impl.SessionGatewayImpl
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object GatewayModule {

    @Provides
    @Singleton
    fun providePlayerGateway(
        dataSource: InMemoryPlayerDataSource
    ) = PlayerGatewayImpl(dataSource)

    @Provides
    @Singleton
    fun provideQuestGateway(
        dataSource: InMemoryQuestDataSource
    ) = QuestGatewayImpl(dataSource)

    @Provides
    @Singleton
    fun provideDiceGateway(
        diceRandomSource: DiceRandomSource
    ) = DiceGatewayImpl(diceRandomSource)

    @Provides
    @Singleton
    fun provideSessionGateway(
        dataSource: InMemorySessionDataSource
    ) = SessionGatewayImpl(dataSource)

    @Provides
    @Singleton
    fun providePostGateway(
        remoteDataSource: PostRemoteDataSource
    ) = PostGatewayImpl(remoteDataSource)
}
