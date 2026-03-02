package com.example.kotlinprac4.data

import com.example.kotlinprac4.data.models.Comment
import com.example.kotlinprac4.data.models.SocialPost
import com.example.kotlinprac4.domain.repository.SocialRepository

class SocialRepositoryImpl(private val dataSource: SocialDataSource) : SocialRepository {

    override suspend fun getPosts(): List<SocialPost> = dataSource.loadPosts()
    override suspend fun getComments(): List<Comment> = dataSource.loadComments()
}