package com.febby.artistexplorerapp.viewmodel

import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.febby.artistexplorerapp.model.Artist
import com.febby.artistexplorerapp.model.Album
import com.febby.artistexplorerapp.data.repository.ArtistRepository
import com.febby.artistexplorerapp.data.service.ApiService
import kotlinx.coroutines.launch

sealed class ArtistUiState {
    object Initial : ArtistUiState()
    object Loading : ArtistUiState()
    data class Success(val artist: Artist, val albums: List<Album>) : ArtistUiState()
    data class Error(val message: String) : ArtistUiState()
}

class ArtistViewModel : ViewModel() {

    var uiState by mutableStateOf<ArtistUiState>(ArtistUiState.Initial)
        private set

    var searchQuery by mutableStateOf("")

    private val repository = ArtistRepository(ApiService.create())

    fun searchArtist() {
        if (searchQuery.isBlank()) {
            uiState = ArtistUiState.Error("Please enter an artist name")
            return
        }

        viewModelScope.launch {
            uiState = ArtistUiState.Loading

            try {
                val artistResponse = repository.searchArtist(searchQuery)
                val artistList = artistResponse?.artists

                if (artistList.isNullOrEmpty()) {
                    uiState = ArtistUiState.Error("Artist not found")
                    return@launch
                }

                val artist = artistList.first()
                val albumsResponse = repository.getAlbums(searchQuery)
                val albums = albumsResponse?.album ?: emptyList()

                uiState = ArtistUiState.Success(artist, albums)

            } catch (e: Exception) {
                uiState = ArtistUiState.Error("Failed to load data: ${e.localizedMessage ?: "Unknown error"}")
            }
        }
    }
}
