package com.nino.music.network

import com.nino.music.models.Music
import com.nino.music.models.MusicServer
import io.reactivex.Observable
import retrofit2.http.GET
import retrofit2.http.Query

interface ApiService {

    @GET("serverInfo")
    fun getServerInfo(host: String): Observable<MusicServer>

    @GET("listMusics")
    fun getMusics(): Observable<List<Music>>

    @GET("music_lyric")
    fun getLyric(@Query("id") id: String, @Query("token") token: String): Observable<List<String>>

}