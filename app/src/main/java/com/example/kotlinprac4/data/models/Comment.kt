package com.example.kotlinprac4.data.models

data class Comment(
    val postId: Int,
    val id: Int,
    val name: String,
    val body: String
)