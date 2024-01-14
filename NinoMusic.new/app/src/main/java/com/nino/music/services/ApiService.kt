package com.nino.music.services

import com.nino.music.models.Music
import com.nino.music.models.ServerInfo
import io.reactivex.Observable
import retrofit2.http.GET
import retrofit2.http.Query

interface ApiService {

    @GET("server_info")
    fun getServerInfo(@Query("token") token: String): Observable<ServerInfo>

    @GET("music_list")
    fun getMusics(@Query("token") token: String): Observable<List<Music>>

    @GET("music_lyric")
    fun getLyric(@Query("id") id: String, @Query("token") token: String): Observable<List<String>>

}