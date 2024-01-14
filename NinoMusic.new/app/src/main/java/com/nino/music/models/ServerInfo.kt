package com.nino.music.models

import com.google.gson.annotations.SerializedName

data class ServerInfo(
    @field:SerializedName("ip_server") val ipServer: String,
    @field:SerializedName("server_name") val serverName: String,
    @field:SerializedName("music_count") val musicCount: String,
    @field:SerializedName("last_update") val lastUpdate: String){
}