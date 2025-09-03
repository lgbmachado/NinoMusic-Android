package com.nino.music.models

import com.google.gson.annotations.SerializedName

data class Music(
    @field:SerializedName("seq") val seq: Int,
    @field:SerializedName("idServer") val idServer: Int,
    @field:SerializedName("artist") val artist: String,
    @field:SerializedName("album") val album: String,
    @field:SerializedName("year") val year: String,
    @field:SerializedName("track") val track: Int,
    @field:SerializedName("musicTitle") val musicTitle: String,
    @field:SerializedName("genre") val genre: String,
    @field:SerializedName("duration") val duration: Int) {
}
