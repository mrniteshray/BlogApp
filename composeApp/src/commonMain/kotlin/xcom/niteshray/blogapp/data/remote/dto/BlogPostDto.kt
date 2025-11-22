package xcom.niteshray.blogapp.data.remote.dto

import kotlinx.serialization.Serializable
import xcom.niteshray.blogapp.domain.model.BlogPost

@Serializable
data class BlogPostDto(
    val id: Int,
    val title: TitleDto,
    val excerpt: ExcerptDto,
    val link: String,
    val date: String
)

@Serializable
data class TitleDto(val rendered: String)

@Serializable
data class ExcerptDto(val rendered: String)

fun BlogPostDto.toDomain() = BlogPost(
    id = id,
    title = title.rendered.removeHtmlTags(),
    excerpt = excerpt.rendered.removeHtmlTags(),
    link = link,
    date = date
)

private fun String.removeHtmlTags() = this.replace(Regex("<[^>]*>"), "").trim()
