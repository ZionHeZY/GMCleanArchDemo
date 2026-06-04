package com.hezy.gm.model.gateway

import com.hezy.gm.model.entity.Post
import kotlinx.coroutines.flow.Flow

interface PostGateway {
    suspend fun getPosts(): Result<List<Post>>
    suspend fun getPostById(id: Int): Result<Post>
    fun observePosts(): Flow<List<Post>>
}
