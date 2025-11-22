package xcom.niteshray.blogapp.presentation.navigation

import kotlinx.serialization.Serializable

@Serializable
sealed class Route {
    @Serializable
    data object BlogList : Route()
    
    @Serializable
    data class BlogDetail(val url: String) : Route()
}
