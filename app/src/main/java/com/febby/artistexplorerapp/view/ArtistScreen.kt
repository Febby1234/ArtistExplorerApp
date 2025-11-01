package com.febby.artistexplorerapp.view

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.clickable
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.febby.artistexplorerapp.model.Album
import com.febby.artistexplorerapp.viewmodel.ArtistUiState
import com.febby.artistexplorerapp.viewmodel.ArtistViewModel

@Composable
fun ArtistScreen(
    viewModel: ArtistViewModel,
    onAlbumSelected: (Album) -> Unit
) {
    val uiState = viewModel.uiState
    var input by remember { mutableStateOf(viewModel.searchQuery) }

    Surface(
        modifier = Modifier.fillMaxSize(),
        color = Color(0xFF232323)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {

            Text(
                text = "Artist Explorer",
                color = Color(0xFFD6C27A),
                style = MaterialTheme.typography.titleLarge
            )

            Spacer(modifier = Modifier.height(12.dp))

            Row(verticalAlignment = Alignment.CenterVertically) {
                OutlinedTextField(
                    value = input,
                    onValueChange = { newText -> input = newText },
                    modifier = Modifier.weight(1f),
                    placeholder = {
                        Text(
                            "Search artist (e.g. John Mayer)",
                            color = Color(0xFFB0AFAF)
                        )
                    },
                    colors = TextFieldDefaults.colors(
                        focusedContainerColor = Color(0xFF2C2C2C),
                        unfocusedContainerColor = Color(0xFF2C2C2C),
                        focusedTextColor = Color(0xFFEDEDED),
                        unfocusedTextColor = Color(0xFFEDEDED),
                        cursorColor = Color(0xFFD6C27A),
                        focusedIndicatorColor = Color(0xFFD6C27A),
                        unfocusedIndicatorColor = Color.Gray
                    )
                )

                Spacer(modifier = Modifier.width(8.dp))

                Button(
                    onClick = {
                        viewModel.searchQuery = input
                        viewModel.searchArtist()
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFD6C27A))
                ) {
                    Text("Search", color = Color(0xFF232323))
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            when (uiState) {
                is ArtistUiState.Initial -> {
                    Text(
                        "Search for a western artist (example: John Mayer)",
                        color = Color(0xFFB0AFAF)
                    )
                }

                is ArtistUiState.Loading -> {
                    Box(
                        modifier = Modifier.fillMaxWidth(),
                        contentAlignment = Alignment.Center
                    ) {
                        CircularProgressIndicator(color = Color(0xFFD6C27A))
                    }
                }

                is ArtistUiState.Error -> {
                    Text(
                        text = uiState.message,
                        color = Color.Red
                    )
                }

                is ArtistUiState.Success -> {
                    val artist = uiState.artist
                    val albums = uiState.albums

                    Row(verticalAlignment = Alignment.CenterVertically) {
                        AsyncImage(
                            model = artist.strArtistThumb ?: artist.strArtistBanner,
                            contentDescription = artist.strArtist,
                            modifier = Modifier
                                .size(120.dp)
                                .clip(RoundedCornerShape(12.dp))
                        )

                        Spacer(modifier = Modifier.width(12.dp))

                        Column {
                            Text(
                                text = artist.strArtist ?: "",
                                color = Color(0xFFD6C27A),
                                fontSize = 20.sp
                            )
                            Text(
                                text = artist.strGenre ?: "",
                                color = Color(0xFFB0AFAF)
                            )
                            Spacer(modifier = Modifier.height(8.dp))
                            Text(
                                text = artist.strBiographyEN ?: "No biography available",
                                color = Color(0xFFEDEDED),
                                maxLines = 4
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(16.dp))

                    if (albums.isEmpty()) {
                        Text(
                            text = "No albums found",
                            color = Color(0xFFB0AFAF)
                        )
                    } else {
                        LazyVerticalGrid(
                            columns = GridCells.Fixed(2),
                            modifier = Modifier.fillMaxHeight()
                        ) {
                            items(albums) { album ->
                                AlbumCard(
                                    album = album,
                                    onClick = { onAlbumSelected(album) }
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun AlbumCard(album: Album, onClick: () -> Unit) {
    Card(
        modifier = Modifier
            .padding(8.dp)
            .fillMaxWidth()
            .clickable { onClick() },
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFF2C2C2C))
    ) {
        Column(modifier = Modifier.padding(8.dp)) {
            AsyncImage(
                model = album.cover,
                contentDescription = album.title,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(140.dp)
                    .clip(RoundedCornerShape(8.dp))
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(text = album.title ?: "", color = Color(0xFFD6C27A))
            Text(
                text = album.year ?: "",
                color = Color(0xFFB0AFAF),
                fontSize = 12.sp
            )
        }
    }
}
