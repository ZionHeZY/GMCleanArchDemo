package com.hezy.gm.domain.mapper

import com.hezy.gm.data.remote.dto.PostDto
import com.hezy.gm.model.entity.Post

object PostMapper {

    fun fromDto(dto: PostDto): Post {
        return Post(
            id = dto.id,
            userId = dto.userId,
            title = dto.title,
            body = dto.body
        )
    }

    fun fromDtoList(dtos: List<PostDto>): List<Post> {
        return dtos.map { fromDto(it) }
    }
}
