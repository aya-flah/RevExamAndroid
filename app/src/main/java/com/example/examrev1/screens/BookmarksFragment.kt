package com.example.examrev1.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.example.examrev1.components.Matches
import com.example.examrev1.components.MatchesCard
import com.example.examrev1.utils.AppDatabase
import com.example.examrev1.utils.MatchEntity
import kotlinx.coroutines.launch

@Composable
fun BookmarksFragment(modifier: Modifier = Modifier) {
    val context = LocalContext.current
    val db = remember(context) { AppDatabase.getDatabase(context) }
    val scope = rememberCoroutineScope()
    val snackbarHostState = remember { SnackbarHostState() }
    val bookmarks by db.matchDao().getAll().collectAsState(initial = emptyList())

    var showDeleteDialog by remember { mutableStateOf(false) }
    var matchToDelete by remember { mutableStateOf<MatchEntity?>(null) }

    Scaffold(
        snackbarHost = { SnackbarHost(snackbarHostState) }
    ) { padding ->
        if (bookmarks.isEmpty()) {
            // Empty state
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding),
                contentAlignment = androidx.compose.ui.Alignment.Center
            ) {
                Text(
                    text = "No bookmarked matches yet",
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
                )
            }
        } else {
            LazyColumn(
                modifier = modifier
                    .fillMaxSize()
                    .padding(padding)
                    .padding(horizontal = 16.dp),
                contentPadding = PaddingValues(vertical = 16.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(bookmarks, key = { it.id }) { matchEntity ->
                    // Convert MatchEntity to Matches for the card
                    val match = Matches(
                        id = matchEntity.id,
                        team1 = matchEntity.team1,
                        team2 = matchEntity.team2,
                        imageteam1 = matchEntity.imageteam1,
                        imageteam2 = matchEntity.imageteam2,
                        date = matchEntity.date,
                        time = matchEntity.time,
                        isBookmarked = true
                    )

                    MatchesCard(
                        matches = match,
                        onCardClick = {
                            matchToDelete = matchEntity
                            showDeleteDialog = true
                        }
                    )
                }
            }
        }
    }

    // Delete confirmation dialog
    if (showDeleteDialog && matchToDelete != null) {
        AlertDialog(
            onDismissRequest = {
                showDeleteDialog = false
                matchToDelete = null
            },
            icon = {
                Icon(
                    imageVector = Icons.Default.Delete,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.error
                )
            },
            title = {
                Text("Remove Bookmark")
            },
            text = {
                Text("Are you sure you want to remove ${matchToDelete!!.team1} vs ${matchToDelete!!.team2} from your bookmarks?")
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        scope.launch {
                            db.matchDao().delete(matchToDelete!!)
                            snackbarHostState.showSnackbar("Match removed from bookmarks")
                            showDeleteDialog = false
                            matchToDelete = null
                        }
                    },
                    colors = ButtonDefaults.textButtonColors(
                        contentColor = MaterialTheme.colorScheme.error
                    )
                ) {
                    Text("Delete")
                }
            },
            dismissButton = {
                TextButton(
                    onClick = {
                        showDeleteDialog = false
                        matchToDelete = null
                    }
                ) {
                    Text("Cancel")
                }
            }
        )
    }
}