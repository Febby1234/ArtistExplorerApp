package com.febby.artistexplorerapp.model

import com.google.gson.annotations.SerializedName

data class ArtistResponse(
    @SerializedName("artists")
    val artists: List<Artist>?
)

data class AlbumResponse(
    @SerializedName("album")
    val album: List<Album>?
)

data class TrackResponse(
    @SerializedName("track")
    val track: List<Track>?
)