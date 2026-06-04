package com.hezy.gm.model.usecase.profile

import com.hezy.gm.model.entity.Profile
import com.hezy.gm.model.gateway.ProfileGateway
import javax.inject.Inject

class CreateProfileUseCase @Inject constructor(
    private val profileGateway: ProfileGateway
) {
    suspend operator fun invoke(profile: Profile): Result<Profile> {
        if (profile.name.isBlank()) {
            return Result.failure(IllegalArgumentException("Profile name cannot be blank"))
        }
        if (profile.role.isBlank()) {
            return Result.failure(IllegalArgumentException("Character class cannot be blank"))
        }
        return profileGateway.createProfile(profile)
    }
}
