package com.hezy.gm.model.usecase.profile

import com.hezy.gm.model.gateway.ProfileGateway
import javax.inject.Inject

class DeleteProfileUseCase @Inject constructor(
    private val profileGateway: ProfileGateway
) {
    suspend operator fun invoke(profileId: String): Result<Unit> {
        if (profileId.isBlank()) {
            return Result.failure(IllegalArgumentException("Profile ID cannot be blank"))
        }
        return profileGateway.deleteProfile(profileId)
    }
}
