package xcom.niteshray.blogapp.presentation.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import org.koin.compose.koinInject
import xcom.niteshray.blogapp.domain.model.BlogPost
import xcom.niteshray.blogapp.presentation.viewmodel.BlogListViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BlogListScreen(
    viewModel: BlogListViewModel = koinInject(),
    onBlogClick: (String) -> Unit
) {
    val state = viewModel.state

    Scaffold(
        topBar = { TopAppBar(title = { Text("Blogs") }) }
    ) { padding ->
        when {
            state.isLoading -> Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                CircularProgressIndicator()
            }
            state.error != null -> Column(Modifier.fillMaxSize().padding(16.dp)) {
                Text("Error: ${state.error}", color = MaterialTheme.colorScheme.error)
                Button(onClick = { viewModel.loadPosts() }) { Text("Retry") }
            }
            else -> LazyColumn(Modifier.fillMaxSize().padding(padding)) {
                items(state.posts) { post ->
                    BlogListItem(post = post, onClick = { onBlogClick(post.link) })
                }
            }
        }
    }
}

@Composable
fun BlogListItem(post: BlogPost, onClick: () -> Unit) {
    Card(
        modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 8.dp)
            .clickable(onClick = onClick),
        elevation = CardDefaults.cardElevation(4.dp)
    ) {
        Column(Modifier.padding(16.dp)) {
            Text(post.title, style = MaterialTheme.typography.titleMedium)
            Spacer(Modifier.height(8.dp))
            Text(post.excerpt, style = MaterialTheme.typography.bodyMedium, maxLines = 3)
            Spacer(Modifier.height(4.dp))
            Text(post.date, style = MaterialTheme.typography.bodySmall, color = Color.Gray)
        }
    }
}
