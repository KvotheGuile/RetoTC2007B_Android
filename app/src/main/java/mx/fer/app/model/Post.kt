package mx.fer.app.model

import java.util.Date


data class Post(
    val id: String,
    val title: String,
    val description: String,
    val linkImg: String?,
    val type: PostType,
    val publishedAt: Date,
    val attachments: List<Attachment>? = null
)

data class Attachment(
    val name: String,
    val url: String
)
