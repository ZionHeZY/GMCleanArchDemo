package com.hezy.gm.model.gateway

import com.hezy.gm.model.entity.Profile
import kotlinx.coroutines.flow.Flow

interface ProfileGateway {
    suspend fun createProfile(profile: Profile): Result<Profile>
    suspend fun updateProfile(profile: Profile): Result<Profile>
    suspend fun deleteProfile(profileId: String): Result<Unit>
    suspend fun getProfileById(profileId: String): Result<Profile>
    fun getAllProfiles(): Flow<List<Profile>>
    fun observeProfiles(): Flow<List<Profile>>
}
