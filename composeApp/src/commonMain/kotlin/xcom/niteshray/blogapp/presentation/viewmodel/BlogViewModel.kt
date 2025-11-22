package xcom.niteshray.blogapp.presentation.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch
import xcom.niteshray.blogapp.domain.GetBlogPostsUseCase
import xcom.niteshray.blogapp.domain.model.BlogPost

data class BlogListState(
    val posts: List<BlogPost> = emptyList(),
    val isLoading: Boolean = false,
    val error: String? = null,
    val isOffline: Boolean = false
)


class BlogListViewModel(
    private val getBlogPostsUseCase: GetBlogPostsUseCase
) : ViewModel() {
    var state by mutableStateOf(BlogListState())
        private set

    init {
        loadPosts()
    }

    fun loadPosts() {
        viewModelScope.launch {
            state = state.copy(isLoading = true, error = null, isOffline = false)
            getBlogPostsUseCase(page = 1, perPage = 50).fold(
                onSuccess = { posts ->
                    state = state.copy(posts = posts, isLoading = false, isOffline = false)
                },
                onFailure = { error ->
                    val isNetworkError = error.message?.contains("UnknownHost", ignoreCase = true) == true ||
                                       error.message?.contains("timeout", ignoreCase = true) == true ||
                                       error.message?.contains("Connection", ignoreCase = true) == true
                    
                    state = state.copy(
                        error = error.message,
                        isLoading = false,
                        isOffline = isNetworkError
                    )
                }
            )
        }
    }
}
