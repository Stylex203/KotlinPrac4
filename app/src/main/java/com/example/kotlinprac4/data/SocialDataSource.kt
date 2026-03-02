package com.example.kotlinprac4.data

import android.content.Context
import com.example.kotlinprac4.data.models.Comment
import com.example.kotlinprac4.data.models.SocialPost
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken


class SocialDataSource(private val context: Context) {

    fun loadPosts(): List<SocialPost> {
        val json = context.assets.open("social_posts.json")
            .bufferedReader().use { it.readText() }
        val gson = Gson()
        val type = object : TypeToken<List<SocialPost>>() {}.type
        return gson.fromJson(json, type)
    }

    fun loadComments(): List<Comment> {
        val json = context.assets.open("comments.json")
            .bufferedReader().use { it.readText() }
        val gson = Gson()
        val type = object : TypeToken<List<Comment>>() {}.type
        return gson.fromJson(json, type)
    }
}