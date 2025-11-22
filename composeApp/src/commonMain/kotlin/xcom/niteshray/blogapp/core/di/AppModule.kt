package xcom.niteshray.blogapp.core.di

import io.ktor.client.HttpClient
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.serialization.kotlinx.json.json
import kotlinx.serialization.json.Json
import org.koin.dsl.module
import xcom.niteshray.blogapp.data.remote.BlogApiService
import xcom.niteshray.blogapp.data.repository.BlogRepositoryImpl
import xcom.niteshray.blogapp.domain.GetBlogPostsUseCase
import xcom.niteshray.blogapp.domain.repository.BlogRepository
import xcom.niteshray.blogapp.presentation.viewmodel.BlogListViewModel

val appModule = module {
    single {
        HttpClient {
            install(ContentNegotiation) {
                json(Json { ignoreUnknownKeys = true })
            }
        }
    }
    single { BlogApiService(get()) }
    single<BlogRepository> { BlogRepositoryImpl(get()) }
    single { GetBlogPostsUseCase(get()) }
    factory { BlogListViewModel(get()) }
}
