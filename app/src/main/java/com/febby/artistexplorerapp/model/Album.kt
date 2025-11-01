package com.febby.artistexplorerapp.model

import com.google.gson.annotations.SerializedName

data class Album(
    @SerializedName("idAlbum") val id: String?,
    @SerializedName("strAlbum") val title: String?,
    @SerializedName("intYearReleased") val year: String?,
    @SerializedName("strGenre") val genre: String?,
    @SerializedName("strDescriptionEN") val description: String?,
    @SerializedName("strAlbumThumb") val cover: String?
)