package com.hezy.gm.data.remote

import com.hezy.gm.data.remote.api.JsonPlaceholderApi
import com.hezy.gm.data.remote.dto.PostDto
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class PostRemoteDataSource @Inject constructor(
    private val api: JsonPlaceholderApi
) {

    suspend fun fetchPosts(): Result<List<PostDto>> {
        return try {
            val response = api.getPosts()
            if (response.isSuccessful) {
                Result.success(response.body() ?: emptyList())
            } else {
                Result.failure(Exception("HTTP ${response.code()}: ${response.message()}"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun fetchPostById(id: Int): Result<PostDto> {
        return try {
            val response = api.getPostById(id)
            if (response.isSuccessful) {
                response.body()?.let {
                    Result.success(it)
                } ?: Result.failure(Exception("Empty response body"))
            } else {
                Result.failure(Exception("HTTP ${response.code()}: ${response.message()}"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
