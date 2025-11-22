package xcom.niteshray.blogapp.data.repository

import xcom.niteshray.blogapp.data.remote.BlogApiService
import xcom.niteshray.blogapp.data.remote.dto.toDomain
import xcom.niteshray.blogapp.domain.model.BlogPost
import xcom.niteshray.blogapp.domain.repository.BlogRepository


class BlogRepositoryImpl(private val apiService: BlogApiService) : BlogRepository {
    override suspend fun getBlogPosts(page: Int, perPage: Int): Result<List<BlogPost>> {
        return try {
            val posts = apiService.getPosts(page, perPage).map { it.toDomain() }
            Result.success(posts)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
