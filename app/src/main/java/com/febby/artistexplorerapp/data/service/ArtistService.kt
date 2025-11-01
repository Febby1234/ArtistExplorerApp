package com.febby.artistexplorerapp.data.service

import com.febby.artistexplorerapp.model.AlbumResponse
import com.febby.artistexplorerapp.model.ArtistResponse
import com.febby.artistexplorerapp.model.TrackResponse
import retrofit2.http.GET
import retrofit2.http.Query

interface ArtistService {

    @GET("search.php")
    suspend fun searchArtist(
        @Query("s") artistName: String): ArtistResponse

    @GET("searchalbum.php")
    suspend fun searchAlbums(
        @Query("s") artistName: String): AlbumResponse

    @GET("album.php")
    suspend fun getAlbumDetail(
        @Query("m") albumId: String): AlbumResponse

    @GET("track.php")
    suspend fun getTracksByAlbum(
        @Query("m") albumId: String): TrackResponse
}

