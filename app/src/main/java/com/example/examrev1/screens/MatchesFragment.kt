package com.example.examrev1.screens

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.AlertDialog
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
import com.example.examrev1.data.SampleData
import com.example.examrev1.utils.AppDatabase
import com.example.examrev1.utils.MatchEntity
import kotlinx.coroutines.launch

@Composable
fun MatchesFragment(modifier: Modifier = Modifier) {
    val scope = rememberCoroutineScope()
    val snackbarHostState = remember { SnackbarHostState() }
    var showAddDialog by remember { mutableStateOf(false) }
    var selectedMatch by remember { mutableStateOf<Matches?>(null) }
    val context = LocalContext.current
    val db = remember(context) { AppDatabase.getDatabase(context) }

    // Get bookmarked matches to check status
    val bookmarkedMatches by db.matchDao().getAll().collectAsState(initial = emptyList())
    val bookmarkedIds = remember(bookmarkedMatches) { bookmarkedMatches.map { it.id }.toSet() }

    // Update matches with bookmark status
    val upcomingMatches = remember(bookmarkedIds) {
        SampleData.matches.map { match ->
            match.copy(isBookmarked = bookmarkedIds.contains(match.id))
        }
    }

    Scaffold(
        snackbarHost = { SnackbarHost(snackbarHostState) }
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(horizontal = 16.dp),
            contentPadding = PaddingValues(vertical = 16.dp)
        ) {
            items(upcomingMatches, key = { it.id }) { match ->
                MatchesCard(
                    matches = match,
                    onCardClick = {
                        if (match.isBookmarked) {
                            // Already bookmarked, show message
                            scope.launch {
                                snackbarHostState.showSnackbar("This match is already bookmarked!")
                            }
                        } else {
                            // Not bookmarked, show dialog
                            selectedMatch = match
                            showAddDialog = true
                        }
                    }
                )
            }
        }
    }

    if (showAddDialog && selectedMatch != null) {
        AlertDialog(
            onDismissRequest = {
                showAddDialog = false
                selectedMatch = null
            },
            title = { Text("Add to Bookmarks") },
            text = {
                Text("Do you want to add ${selectedMatch!!.team1} vs ${selectedMatch!!.team2} to your bookmarks?")
            },
            confirmButton = {
                TextButton(onClick = {
                    scope.launch {
                        db.matchDao().insert(MatchEntity.fromMatch(selectedMatch!!))
                        snackbarHostState.showSnackbar("Match added to bookmarks!")
                        showAddDialog = false
                        selectedMatch = null
                    }
                }) { Text("Yes") }
            },
            dismissButton = {
                TextButton(onClick = {
                    showAddDialog = false
                    selectedMatch = null
                }) { Text("No") }
            }
        )
    }
}