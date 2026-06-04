package com.hezy.gm.domain.di

import com.hezy.gm.domain.impl.MetricGatewayImpl
import com.hezy.gm.domain.impl.ProfileGatewayImpl
import com.hezy.gm.domain.impl.PostGatewayImpl
import com.hezy.gm.domain.impl.TaskGatewayImpl
import com.hezy.gm.domain.impl.RecordGatewayImpl
import com.hezy.gm.model.gateway.MetricGateway
import com.hezy.gm.model.gateway.ProfileGateway
import com.hezy.gm.model.gateway.PostGateway
import com.hezy.gm.model.gateway.TaskGateway
import com.hezy.gm.model.gateway.RecordGateway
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
    abstract fun bindProfileGateway(impl: ProfileGatewayImpl): ProfileGateway

    @Singleton
    @Binds
    abstract fun bindTaskGateway(impl: TaskGatewayImpl): TaskGateway

    @Singleton
    @Binds
    abstract fun bindMetricGateway(impl: MetricGatewayImpl): MetricGateway

    @Singleton
    @Binds
    abstract fun bindRecordGateway(impl: RecordGatewayImpl): RecordGateway

    @Singleton
    @Binds
    abstract fun bindPostGateway(impl: PostGatewayImpl): PostGateway
}
