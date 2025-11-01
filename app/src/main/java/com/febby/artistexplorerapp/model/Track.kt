package com.febby.artistexplorerapp.model

import com.google.gson.annotations.SerializedName

data class Track(
    @SerializedName("idTrack") val idTrack: String?,
    @SerializedName("idAlbum") val idAlbum: String?,
    @SerializedName("strTrack") val strTrack: String?,
    @SerializedName("strArtist") val strArtist: String?,
    @SerializedName("strAlbum") val strAlbum: String?,
    @SerializedName("strDuration") val strDuration: String?
)

