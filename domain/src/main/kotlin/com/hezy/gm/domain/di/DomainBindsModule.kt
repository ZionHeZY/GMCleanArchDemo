package com.hezy.gm.domain.di

import com.hezy.gm.domain.impl.DiceGatewayImpl
import com.hezy.gm.domain.impl.PlayerGatewayImpl
import com.hezy.gm.domain.impl.PostGatewayImpl
import com.hezy.gm.domain.impl.QuestGatewayImpl
import com.hezy.gm.domain.impl.SessionGatewayImpl
import com.hezy.gm.model.gateway.DiceGateway
import com.hezy.gm.model.gateway.PlayerGateway
import com.hezy.gm.model.gateway.PostGateway
import com.hezy.gm.model.gateway.QuestGateway
import com.hezy.gm.model.gateway.SessionGateway
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class DomainBindsModule {

    @Singleton
    @Binds
    abstract fun bindPlayerGateway(impl: PlayerGatewayImpl): PlayerGateway

    @Singleton
    @Binds
    abstract fun bindQuestGateway(impl: QuestGatewayImpl): QuestGateway

    @Singleton
    @Binds
    abstract fun bindDiceGateway(impl: DiceGatewayImpl): DiceGateway

    @Singleton
    @Binds
    abstract fun bindSessionGateway(impl: SessionGatewayImpl): SessionGateway

    @Singleton
    @Binds
    abstract fun bindPostGateway(impl: PostGatewayImpl): PostGateway
}
