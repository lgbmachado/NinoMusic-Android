package com.nino.music.models

import com.google.gson.annotations.SerializedName

data class Music(
    @field:SerializedName("idServer") val id: Long,
    @field:SerializedName("musicTitle") val title: String,
    @field:SerializedName("artist") val artist: String,
    @field:SerializedName("album") val album: String,
    @field:SerializedName("genre") val genre: String,
    @field:SerializedName("year") val year: String,
    @field:SerializedName("lastUpdate") val lastUpdate: String){
}