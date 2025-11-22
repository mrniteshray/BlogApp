package xcom.niteshray.blogapp.domain

import xcom.niteshray.blogapp.domain.repository.BlogRepository

class GetBlogPostsUseCase(private val repository: BlogRepository) {
    suspend operator fun invoke(page: Int = 1, perPage: Int = 10) =
        repository.getBlogPosts(page, perPage)
}
