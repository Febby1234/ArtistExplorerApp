package com.febby.artistexplorerapp.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.febby.artistexplorerapp.model.Album
import com.febby.artistexplorerapp.model.Track
import com.febby.artistexplorerapp.data.repository.ArtistRepository
import com.febby.artistexplorerapp.data.service.ApiService
import kotlinx.coroutines.launch

sealed class AlbumUiState {
    object Loading : AlbumUiState()
    data class Success(val album: Album?, val tracks: List<Track>) : AlbumUiState()
    data class Error(val message: String) : AlbumUiState()
    object Initial : AlbumUiState()
}

class AlbumDetailViewModel : ViewModel() {

    var uiState by mutableStateOf<AlbumUiState>(AlbumUiState.Initial)
        private set

    private val repository = ArtistRepository(ApiService.create())

    fun loadAlbum(albumId: String) {
        viewModelScope.launch {
            uiState = AlbumUiState.Loading
            try {
                val albumResponse = repository.getAlbums("")
                val trackResponse = repository.getTracks(albumId)

                val album = albumResponse?.album?.find { it.id == albumId }
                val tracks = trackResponse?.track ?: emptyList()

                if (album == null && tracks.isEmpty()) {
                    uiState = AlbumUiState.Error("Album data not found")
                } else {
                    uiState = AlbumUiState.Success(album, tracks)
                }

            } catch (e: Exception) {
                uiState = AlbumUiState.Error("Error: ${e.message}")
            }
        }
    }
}