package com.febby.artistexplorerapp.data.service

import com.febby.artistexplorerapp.model.AlbumResponse
import com.febby.artistexplorerapp.model.ArtistResponse
import com.febby.artistexplorerapp.model.TrackResponse
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.GET
import retrofit2.http.Query

interface ApiService {
    @GET("search.php")
    suspend fun searchArtist(@Query("s") artistName: String): ArtistResponse

    @GET("searchalbum.php")
    suspend fun getAlbums(@Query("s") artistName: String): AlbumResponse

    @GET("album.php")
    suspend fun getAlbumDetail(@Query("m") albumId: String): AlbumResponse?

    @GET("track.php")
    suspend fun getTracks(@Query("m") albumId: String): TrackResponse

    companion object {
        fun create(): ApiService {
            val retrofit = Retrofit.Builder()
                .baseUrl("https://www.theaudiodb.com/api/v1/json/3/")
                .addConverterFactory(GsonConverterFactory.create())
                .build()
            return retrofit.create(ApiService::class.java)
        }
    }
}
