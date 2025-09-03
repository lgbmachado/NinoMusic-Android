package com.nino.music.models

import com.google.gson.annotations.SerializedName

data class MusicServer(
    @field:SerializedName("server_name") val serverName: String,
    @field:SerializedName("music_count") val musicCount: Int,
    @field:SerializedName("last_update") val lastUpdate: String,
    val ipServer: String) {
}