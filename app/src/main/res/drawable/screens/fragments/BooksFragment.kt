package com.example.revision1.screens.fragments

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.revision1.data.models.Book
import com.example.revision1.viewmodels.BookViewModel

@Composable
fun BooksFragment(bookViewModel: BookViewModel) {
    val availableBooks by bookViewModel.availableBooks.collectAsState(initial = emptyList())

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp)
    ) {
        items(availableBooks) { book ->
            BookItem(
                book = book,
                onBorrow = { bookViewModel.borrowBook(book.id) }
            )
            Spacer(modifier = Modifier.height(8.dp))
        }
    }
}

@Composable
fun BookItem(book: Book, onBorrow: () -> Unit) {
    Card(
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        ) {
            Text(
                text = book.title,
                style = MaterialTheme.typography.titleMedium
            )
            Text(
                text = "Author: ${book.author}",
                style = MaterialTheme.typography.bodyMedium
            )
            Text(
                text = "Genre: ${book.genre}",
                style = MaterialTheme.typography.bodyMedium
            )
            Text(
                text = "Date Added: ${book.dateAdded}",
                style = MaterialTheme.typography.bodySmall
            )

            Spacer(modifier = Modifier.height(8.dp))

            Button(
                onClick = onBorrow,
                modifier = Modifier.align(Alignment.End)
            ) {
                Text("Reserve")
            }
        }
    }
}