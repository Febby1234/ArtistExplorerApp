package com.febby.artistexplorerapp.data.repository

import com.febby.artistexplorerapp.model.AlbumResponse
import com.febby.artistexplorerapp.model.ArtistResponse
import com.febby.artistexplorerapp.model.TrackResponse
import com.febby.artistexplorerapp.data.service.ApiService

class ArtistRepository(private val apiService: ApiService) {

    suspend fun searchArtist(name: String): ArtistResponse? {
        return try {
            apiService.searchArtist(name)
        } catch (e: Exception) {
            null
        }
    }

    suspend fun getAlbums(name: String): AlbumResponse? {
        return try {
            apiService.getAlbums(name)
        } catch (e: Exception) {
            null
        }
    }

    suspend fun getTracks(albumId: String): TrackResponse? {
        return try {
            apiService.getTracks(albumId)
        } catch (e: Exception) {
            null
        }
    }
}
