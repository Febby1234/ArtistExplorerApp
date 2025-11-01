package com.febby.artistexplorerapp.view

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.febby.artistexplorerapp.model.Track
import com.febby.artistexplorerapp.viewmodel.AlbumDetailViewModel
import com.febby.artistexplorerapp.viewmodel.AlbumUiState

@Composable
fun AlbumDetailScreen(
    viewModel: AlbumDetailViewModel,
    albumId: String,
    onBack: () -> Unit
) {
    val state = viewModel.uiState

    LaunchedEffect(albumId) {
        viewModel.loadAlbum(albumId)
    }

    Surface(
        modifier = Modifier.fillMaxSize(),
        color = Color(0xFF232323)
    ) {
        Column(
            modifier = Modifier
                .verticalScroll(rememberScrollState())
                .padding(16.dp)
        ) {

            Text(
                text = "〈 Back",
                color = Color(0xFFD6C27A),
                style = MaterialTheme.typography.titleMedium,
                modifier = Modifier
                    .padding(bottom = 8.dp)
                    .clickable { onBack() }
            )

            when (val currentState = state) {

                is AlbumUiState.Initial -> {
                    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                        Text(
                            text = "Loading album...",
                            color = Color(0xFFB0AFAF)
                        )
                    }
                }

                is AlbumUiState.Loading -> {
                    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                        CircularProgressIndicator(color = Color(0xFFD6C27A))
                    }
                }

                is AlbumUiState.Error -> {
                    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                        Text(
                            text = currentState.message,
                            color = Color.Red
                        )
                    }
                }

                is AlbumUiState.Success -> {
                    val album = currentState.album
                    val tracks = currentState.tracks

                    if (album == null) {
                        Text(
                            text = "Album data not available.",
                            color = Color(0xFFB0AFAF),
                            modifier = Modifier.align(Alignment.CenterHorizontally)
                        )
                    } else {
                        Card(
                            shape = RoundedCornerShape(18.dp),
                            colors = CardDefaults.cardColors(containerColor = Color(0xFF2C2C2C)),
                            border = BorderStroke(0.5.dp, Color(0xFF444444)),
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 8.dp)
                        ) {
                            Column(modifier = Modifier.padding(12.dp)) {
                                AsyncImage(
                                    model = album.cover,
                                    contentDescription = album.title,
                                    contentScale = ContentScale.Crop,
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .aspectRatio(1f)
                                        .clip(RoundedCornerShape(18.dp))
                                )

                                Spacer(modifier = Modifier.height(12.dp))

                                Text(
                                    text = album.title ?: "",
                                    fontSize = 20.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = Color(0xFFD6C27A)
                                )

                                Text(
                                    text = "${album.year ?: ""} • ${album.genre ?: ""}",
                                    fontSize = 14.sp,
                                    color = Color(0xFFB0AFAF)
                                )

                                Spacer(modifier = Modifier.height(8.dp))

                                Text(
                                    text = album.description ?: "No description available.",
                                    fontSize = 14.sp,
                                    color = Color(0xFFEDEDED)
                                )
                            }
                        }

                        Spacer(modifier = Modifier.height(24.dp))

                        Text(
                            text = "Tracks",
                            color = Color(0xFFD6C27A),
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.padding(start = 8.dp, bottom = 8.dp)
                        )

                        if (tracks.isEmpty()) {
                            Text(
                                text = "No tracks found.",
                                color = Color(0xFFB0AFAF),
                                modifier = Modifier.padding(start = 8.dp)
                            )
                        } else {
                            Column {
                                tracks.forEachIndexed { index, track ->
                                    TrackRow(number = index + 1, track = track)
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun TrackRow(number: Int, track: Track) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 6.dp, horizontal = 8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .size(28.dp)
                .clip(RoundedCornerShape(50))
                .background(Color(0xFFD6C27A)),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = number.toString(),
                color = Color(0xFF232323),
                fontWeight = FontWeight.Bold,
                fontSize = 14.sp
            )
        }

        Spacer(modifier = Modifier.width(12.dp))

        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = track.strTrack ?: "",
                color = Color(0xFFEDEDED),
                fontSize = 16.sp
            )
        }

        Text(
            text = track.strDuration ?: "",
            color = Color(0xFFB0AFAF),
            fontSize = 14.sp
        )
    }
}