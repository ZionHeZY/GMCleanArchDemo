package com.hezy.gm.domain.impl

import com.hezy.gm.data.local.InMemoryProfileDataSource
import com.hezy.gm.model.entity.Profile
import com.hezy.gm.model.gateway.ProfileGateway
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class ProfileGatewayImpl @Inject constructor(
    private val profileDataSource: InMemoryProfileDataSource
) : ProfileGateway {

    override suspend fun createProfile(player: Profile): Result<Profile> = runCatching {
        profileDataSource.addProfile(player)
    }

    override suspend fun updateProfile(player: Profile): Result<Profile> = runCatching {
        profileDataSource.updateProfile(player)
    }

    override suspend fun deleteProfile(profileId: String): Result<Unit> = runCatching {
        val removed = profileDataSource.removeProfile(profileId)
        if (!removed) throw IllegalStateException("Profile not found")
    }

    override suspend fun getProfileById(profileId: String): Result<Profile> = runCatching {
        profileDataSource.getProfileById(profileId)
            ?: throw IllegalStateException("Profile not found")
    }

    override fun getAllProfiles(): Flow<List<Profile>> = flow {
        emit(profileDataSource.getAllProfiles())
    }

    override fun observeProfiles(): Flow<List<Profile>> = profileDataSource.profiles
}
