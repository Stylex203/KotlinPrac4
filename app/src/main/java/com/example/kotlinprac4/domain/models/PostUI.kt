package com.example.kotlinprac4.domain.models

import com.example.kotlinprac4.data.models.SocialPost

data class PostUI(
    val post: SocialPost,
    val state: LoadState
)