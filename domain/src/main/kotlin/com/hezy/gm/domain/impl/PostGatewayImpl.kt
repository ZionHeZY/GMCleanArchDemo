package com.hezy.gm.domain.impl

import com.hezy.gm.data.remote.PostRemoteDataSource
import com.hezy.gm.domain.mapper.PostMapper
import com.hezy.gm.model.entity.Post
import com.hezy.gm.model.gateway.PostGateway
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class PostGatewayImpl @Inject constructor(
    private val remoteDataSource: PostRemoteDataSource
) : PostGateway {

    private val _posts = MutableStateFlow<List<Post>>(emptyList())

    override suspend fun getPosts(): Result<List<Post>> {
        return remoteDataSource.fetchPosts().map { dtos ->
            val posts = PostMapper.fromDtoList(dtos)
            _posts.value = posts
            posts
        }
    }

    override suspend fun getPostById(id: Int): Result<Post> {
        return remoteDataSource.fetchPostById(id).map { dto ->
            PostMapper.fromDto(dto)
        }
    }

    override fun observePosts(): Flow<List<Post>> = _posts.asStateFlow()
}
