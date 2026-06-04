package com.hezy.gm.core.di

import com.hezy.gm.data.local.InMemoryProfileDataSource
import com.hezy.gm.data.local.InMemoryTaskDataSource
import com.hezy.gm.data.local.InMemoryRecordDataSource
import com.hezy.gm.data.remote.MetricRandomSource
import com.hezy.gm.data.remote.PostRemoteDataSource
import com.hezy.gm.domain.impl.MetricGatewayImpl
import com.hezy.gm.domain.impl.ProfileGatewayImpl
import com.hezy.gm.domain.impl.PostGatewayImpl
import com.hezy.gm.domain.impl.TaskGatewayImpl
import com.hezy.gm.domain.impl.RecordGatewayImpl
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
    fun provideProfileGateway(
        dataSource: InMemoryProfileDataSource
    ) = ProfileGatewayImpl(dataSource)

    @Provides
    @Singleton
    fun provideTaskGateway(
        dataSource: InMemoryTaskDataSource
    ) = TaskGatewayImpl(dataSource)

    @Provides
    @Singleton
    fun provideMetricGateway(
        diceRandomSource: MetricRandomSource
    ) = MetricGatewayImpl(diceRandomSource)

    @Provides
    @Singleton
    fun provideRecordGateway(
        dataSource: InMemoryRecordDataSource
    ) = RecordGatewayImpl(dataSource)

    @Provides
    @Singleton
    fun providePostGateway(
        remoteDataSource: PostRemoteDataSource
    ) = PostGatewayImpl(remoteDataSource)
}
