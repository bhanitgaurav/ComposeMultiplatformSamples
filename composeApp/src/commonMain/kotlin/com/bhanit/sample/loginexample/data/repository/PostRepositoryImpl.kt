/*
 * Implemented by Bhanit Gaurav
 * Date: 20 Dec 2025
 *
 * This file is part of a learning and experimental project.
 * It was written to explore concepts, patterns, and APIs
 * through hands-on practice and personal experimentation.
 *
 * Website: https://bhanit.com
 * GitHub: https://github.com/bhanitgaurav
 * Medium: https://medium.com/@bhanitgaurav 
 */

package com.bhanit.sample.loginexample.data.repository

import com.bhanit.sample.loginexample.domain.model.Post
import com.bhanit.sample.loginexample.domain.repository.PostRepository
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.get
import io.ktor.client.request.parameter

class PostRepositoryImpl(
    private val httpClient: HttpClient,
) : PostRepository {

    private val BASE_URL = "https://jsonplaceholder.typicode.com/posts"

    override suspend fun getPosts(page: Int, limit: Int): Result<List<Post>> {
        return try {
            val posts: List<Post> = httpClient.get(BASE_URL) {
                parameter("_page", page)
                parameter("_limit", limit)
            }.body()
            Result.success(posts)
        } catch (e: Exception) {
            e.printStackTrace()
            Result.failure(e)
        }
    }
}
