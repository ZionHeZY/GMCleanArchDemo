package com.hezy.gm.model.usecase.post

import com.hezy.gm.model.entity.Post
import com.hezy.gm.model.gateway.PostGateway
import javax.inject.Inject

class GetPostsUseCase @Inject constructor(
    private val postGateway: PostGateway
) {
    suspend operator fun invoke(): Result<List<Post>> {
        return postGateway.getPosts()
    }
}
