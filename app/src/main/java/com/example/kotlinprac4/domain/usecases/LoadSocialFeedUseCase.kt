package com.example.kotlinprac4.domain.usecases


import com.example.kotlinprac4.data.models.Comment
import com.example.kotlinprac4.domain.models.LoadState
import com.example.kotlinprac4.domain.models.PostUI
import com.example.kotlinprac4.domain.repository.SocialRepository
import kotlinx.coroutines.async
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.delay
import kotlin.random.Random

class LoadSocialFeedUseCase(private val repository: SocialRepository) {

    suspend fun execute(): List<PostUI> {
        val posts = repository.getPosts()
        return posts.map { post ->
            PostUI(post, LoadState.Loading)
        }
    }

    // ✅ УПРОЩЕННАЯ версия БЕЗ искусственных ошибок
    suspend fun loadPostData(
        postUI: PostUI,
        allComments: List<Comment>,
        onUpdate: (PostUI) -> Unit
    ) {
        coroutineScope {
            try {
                // Имитация загрузки аватара
                val avatarTask = async {
                    delay(Random.nextLong(500, 1500))
                    postUI.post.avatarUrl
                }

                // Имитация загрузки комментариев ✅ БЕЗ error()
                val commentsTask = async {
                    delay(Random.nextLong(700, 1800))
                    allComments.filter { it.postId == postUI.post.id }
                }

                val avatar = avatarTask.await()
                val comments = commentsTask.await()

                onUpdate(postUI.copy(state = LoadState.Ready(avatar, comments)))

            } catch (e: Exception) {
                // ✅ Ловим ВСЕ исключения
                onUpdate(postUI.copy(state = LoadState.Error("Загрузка не удалась: ${e.message}")))
            }
        }
    }
}