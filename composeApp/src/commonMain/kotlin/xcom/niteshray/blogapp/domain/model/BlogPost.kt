package xcom.niteshray.blogapp.domain.model

data class BlogPost(
    val id: Int,
    val title: String,
    val excerpt: String,
    val link: String,
    val date: String,
    val authorName: String = ""
)
