package com.alisia.perpustakaanmini.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.alisia.perpustakaanmini.model.Book

@Composable
fun FavoritesScreen(
    favoriteBooks: List<Book>,
    onBookClick: (String) -> Unit,
    onToggleFavorite: (String) -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        Text("Buku Favorit", style = MaterialTheme.typography.headlineSmall)

        if (favoriteBooks.isEmpty()) {
            Text("Belum ada buku favorit.")
        } else {
            LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                items(items = favoriteBooks, key = { it.id }) { book ->
                    Card(modifier = Modifier.fillMaxWidth()) {
                        Column(Modifier.padding(12.dp)) {
                            Text(book.title, style = MaterialTheme.typography.titleMedium)
                            Text("Penulis: ${book.author}")
                            Button(onClick = { onBookClick(book.id) }) {
                                Text("Lihat Detail")
                            }
                            Button(onClick = { onToggleFavorite(book.id) }) {
                                Text("Hapus Favorit")
                            }
                        }
                    }
                }
            }
        }
    }
}