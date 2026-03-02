package com.example.kotlinprac4.ui.feed

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import coil.compose.AsyncImage
import com.example.kotlinprac4.data.SocialDataSource
import com.example.kotlinprac4.domain.models.PostUI

@Composable
fun SocialFeedScreen(
    modifier: Modifier = Modifier  // ✅ Добавили параметр modifier
) {
    val context = LocalContext.current
    val dataSource = remember { SocialDataSource(context) }
    val factory = remember(dataSource) { SocialFeedViewModelFactory(dataSource) }
    val viewModel: SocialFeedViewModel = viewModel(factory = factory)

    LaunchedEffect(Unit) {
        viewModel.loadFeed()
    }

    SocialFeedContent(viewModel, modifier)  // ✅ Передаем modifier
}
@Composable
private fun SocialFeedContent(
    viewModel: SocialFeedViewModel,
    modifier: Modifier = Modifier  // ✅ Добавили параметр modifier
) {
    Column(modifier = modifier.fillMaxSize()) {  // ✅ Применяем modifier
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp, 30.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text("Social Feed", style = MaterialTheme.typography.titleLarge)
            IconButton(onClick = { viewModel.loadFeed() }) {
                Icon(Icons.Default.Refresh, contentDescription = "Refresh")
            }
        }

        Divider()

        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(8.dp, 2.dp)
        ) {
            items(viewModel.posts) { postUI ->
                PostCard(postUI)
            }
        }
    }
}

@Composable
fun PostCard(postUI: com.example.kotlinprac4.domain.models.PostUI) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 6.dp),
        elevation = CardDefaults.cardElevation(4.dp)
    ) {
        Column(modifier = Modifier.padding(12.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.Top
            ) {
                when (val state = postUI.state) {
                    is com.example.kotlinprac4.domain.models.LoadState.Ready -> {
                        AsyncImage(
                            model = state.avatar,
                            contentDescription = "Avatar",
                            modifier = Modifier
                                .size(50.dp)
                                .clip(CircleShape)
                                .background(Color.LightGray),
                            contentScale = ContentScale.Crop
                        )
                    }
                    else -> {
                        Box(
                            modifier = Modifier
                                .size(50.dp)
                                .clip(CircleShape)
                                .background(Color.LightGray)
                        )
                    }
                }

                Spacer(modifier = Modifier.width(12.dp))

                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = postUI.post.title,
                        style = MaterialTheme.typography.titleMedium
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(text = postUI.post.body)
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            when (val state = postUI.state) {
                is com.example.kotlinprac4.domain.models.LoadState.Loading -> {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        CircularProgressIndicator(modifier = Modifier.size(18.dp))
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("Загрузка данных...")
                    }
                }
                is com.example.kotlinprac4.domain.models.LoadState.Error -> {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Default.Refresh, contentDescription = null, tint = Color.Red)
                        Spacer(modifier = Modifier.width(6.dp))
                        Text("Ошибка загрузки", color = Color.Red)
                    }
                }
                is com.example.kotlinprac4.domain.models.LoadState.Ready -> {
                    Divider(modifier = Modifier.padding(vertical = 8.dp))
                    Text("Комментарии:", style = MaterialTheme.typography.labelLarge)
                    state.comments.forEach { comment ->
                        Text(
                            text = "• ${comment.name}: ${comment.body}",
                            modifier = Modifier.padding(top = 4.dp),
                            style = MaterialTheme.typography.bodySmall
                        )
                    }
                }
            }
        }
    }
}