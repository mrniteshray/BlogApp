package xcom.niteshray.blogapp.data.remote

import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.get
import io.ktor.client.request.parameter
import xcom.niteshray.blogapp.data.remote.dto.BlogPostDto

class BlogApiService(private val client: HttpClient) {
    suspend fun getPosts(page: Int, perPage: Int): List<BlogPostDto> {
        return client.get("https://blog.vrid.in/wp-json/wp/v2/posts") {
            parameter("per_page", perPage)
            parameter("page", page)
        }.body()
    }
}
