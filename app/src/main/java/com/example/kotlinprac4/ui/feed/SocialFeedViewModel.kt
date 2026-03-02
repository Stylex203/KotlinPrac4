package com.example.kotlinprac4.ui.feed

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.kotlinprac4.data.SocialDataSource
import com.example.kotlinprac4.data.SocialRepositoryImpl
import com.example.kotlinprac4.domain.models.PostUI
import com.example.kotlinprac4.domain.usecases.LoadSocialFeedUseCase
import kotlinx.coroutines.Job
import kotlinx.coroutines.launch

class SocialFeedViewModel(private val dataSource: SocialDataSource) : ViewModel() {

    var posts by mutableStateOf<List<PostUI>>(emptyList())
        private set

    private val repository = SocialRepositoryImpl(dataSource)
    private val loadFeedUseCase = LoadSocialFeedUseCase(repository)

    fun loadFeed() {
        viewModelScope.launch {
            try {
                val allComments = repository.getComments()
                posts = loadFeedUseCase.execute()

                // ✅ Последовательно загружаем данные для каждого поста
                posts.forEach { postUI ->
                    launch {
                        loadFeedUseCase.loadPostData(postUI, allComments) { updatedPost ->
                            posts = posts.map {
                                if (it.post.id == updatedPost.post.id) updatedPost else it
                            }
                        }
                    }
                }
            } catch (e: Exception) {
                posts = emptyList()
            }
        }
    }
}