package com.bhanit.sample.loginexample.domain.repository

import com.bhanit.sample.loginexample.domain.model.Post

interface PostRepository {
    suspend fun getPosts(page: Int, limit: Int): Result<List<Post>>
}
