package xcom.niteshray.blogapp.domain.repository

import xcom.niteshray.blogapp.domain.model.BlogPost

interface BlogRepository {
    suspend fun getBlogPosts(page: Int, perPage: Int): Result<List<BlogPost>>
}
