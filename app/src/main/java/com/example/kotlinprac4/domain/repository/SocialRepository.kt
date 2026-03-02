package com.example.kotlinprac4.domain.repository

import com.example.kotlinprac4.data.models.Comment
import com.example.kotlinprac4.data.models.SocialPost


interface SocialRepository {
    suspend fun getPosts(): List<SocialPost>
    suspend fun getComments(): List<Comment>
}