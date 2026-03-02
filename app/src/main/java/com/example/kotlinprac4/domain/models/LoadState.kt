package com.example.kotlinprac4.domain.models

sealed class LoadState {
    object Loading : LoadState()
    data class Ready(val avatar: String, val comments: List<com.example.kotlinprac4.data.models.Comment>) : LoadState()
    data class Error(val msg: String) : LoadState()
}