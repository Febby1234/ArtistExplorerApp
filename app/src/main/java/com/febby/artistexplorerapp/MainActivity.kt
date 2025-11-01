package com.febby.artistexplorerapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.graphics.Color
import com.febby.artistexplorerapp.model.Album
import com.febby.artistexplorerapp.view.ArtistScreen
import com.febby.artistexplorerapp.view.AlbumDetailScreen
import com.febby.artistexplorerapp.viewmodel.ArtistViewModel
import com.febby.artistexplorerapp.viewmodel.AlbumDetailViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            ArtistExplorerApp()
        }
    }
}

@Composable
fun ArtistExplorerApp() {
    var currentScreen by remember { mutableStateOf("artist") }

    var selectedAlbum by remember { mutableStateOf<Album?>(null) }

    val artistViewModel = remember { ArtistViewModel() }
    val albumDetailViewModel = remember { AlbumDetailViewModel() }

    Surface(color = Color(0xFF232323)) {
        when (currentScreen) {

            "artist" -> {
                ArtistScreen(
                    viewModel = artistViewModel,
                    onAlbumSelected = { album ->
                        selectedAlbum = album
                        currentScreen = "albumDetail"
                    }
                )
            }

            "albumDetail" -> {
                selectedAlbum?.let { album ->
                    AlbumDetailScreen(
                        viewModel = albumDetailViewModel,
                        albumId = album.id ?: "",
                        onBack = {
                            currentScreen = "artist"
                        }
                    )
                } ?: run {
                    currentScreen = "artist"
                }
            }
        }
    }
}
