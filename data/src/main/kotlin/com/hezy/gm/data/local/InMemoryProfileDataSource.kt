package com.hezy.gm.data.local

import com.hezy.gm.model.entity.Profile
import com.hezy.gm.model.entity.ProfileMeta
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import java.util.UUID
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class InMemoryProfileDataSource @Inject constructor() {

    private val _profiles = MutableStateFlow<List<Profile>>(
        listOf(
            Profile(
                id = UUID.randomUUID().toString(),
                name = "Alice",
                role = "Engineer",
                level = 5,
                hp = 85,
                maxHp = 100,
                meta = ProfileMeta(strength = 16, constitution = 14, charisma = 15)
            ),
            Profile(
                id = UUID.randomUUID().toString(),
                name = "Bob",
                role = "Designer",
                level = 7,
                hp = 45,
                maxHp = 60,
                meta = ProfileMeta(intelligence = 18, wisdom = 16)
            ),
            Profile(
                id = UUID.randomUUID().toString(),
                name = "Charlie",
                role = "Manager",
                level = 4,
                hp = 72,
                maxHp = 80,
                meta = ProfileMeta(dexterity = 17, wisdom = 14)
            )
        )
    )
    val profiles: Flow<List<Profile>> = _profiles.asStateFlow()

    fun addProfile(profile: Profile): Profile {
        _profiles.update { it + profile }
        return profile
    }

    fun updateProfile(profile: Profile): Profile {
        _profiles.update { list ->
            list.map { if (it.id == profile.id) profile else it }
        }
        return profile
    }

    fun removeProfile(profileId: String): Boolean {
        val originalSize = _profiles.value.size
        _profiles.update { it.filter { p -> p.id != profileId } }
        return _profiles.value.size < originalSize
    }

    fun getProfileById(profileId: String): Profile? {
        return _profiles.value.find { it.id == profileId }
    }

    fun getAllProfiles(): List<Profile> = _profiles.value
}
