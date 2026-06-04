package com.hezy.gm.model.usecase.profile

import com.hezy.gm.model.entity.Profile
import com.hezy.gm.model.gateway.ProfileGateway
import com.hezy.gm.model.usecase.FlowUseCase
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetProfilesUseCase @Inject constructor(
    private val profileGateway: ProfileGateway
) : FlowUseCase<List<Profile>>() {

    override fun setupFlow(): Flow<List<Profile>> {
        return profileGateway.observeProfiles()
    }
}
