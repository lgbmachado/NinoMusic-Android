package com.nino.music.viewmodel

import android.content.Context
import android.media.MediaPlayer
import android.os.Handler
import android.os.Looper
import android.view.View
import android.widget.ImageView
import androidx.databinding.BindingAdapter
import androidx.databinding.ObservableBoolean
import androidx.databinding.ObservableField
import com.bumptech.glide.Glide
import com.bumptech.glide.request.RequestOptions
import com.nino.music.R
import com.nino.music.models.Music
import com.nino.music.network.ServiceFactory
import com.nino.music.repositories.MusicsRepository
import com.nino.music.utils.Util
import io.reactivex.observers.DisposableObserver
import java.util.*

class MusicsViewModel(var context: Context?, var musicsListener: MusicsListener): MusicsRepository.MusicsListener {

    interface MusicsListener {
        fun  onMusicsChanged(musics: List<Music>)
    }

    var idxMusicPlaying: Int = -1

    var id: ObservableField<Long> = ObservableField<Long>(-1)
    var infoMessage: ObservableField<String> = ObservableField<String>("")
    var isInfo: ObservableBoolean = ObservableBoolean(true)
    var isProgress: ObservableBoolean = ObservableBoolean(false)
    var isEmpty: ObservableBoolean = ObservableBoolean(true)
    val mediaPlayer: MediaPlayer = MediaPlayer()
    var isPlaying: ObservableBoolean = ObservableBoolean(false)
    var isPaused: ObservableBoolean = ObservableBoolean(false)
    var musicPlayingName: ObservableField<String> = ObservableField<String>("")
    var musicPlayingArtist: ObservableField<String> = ObservableField<String>("")
    var maxProgress: ObservableField<Int> = ObservableField<Int>(0)
    var progress: ObservableField<Int> = ObservableField<Int>(0)
    var musicTimer: ObservableField<String> = ObservableField<String>("00:00")
    var musicAlbum: ObservableField<String> = ObservableField<String>("")
    var musicYear: ObservableField<String> = ObservableField<String>("")
    var musicGenre: ObservableField<String> = ObservableField<String>("")


    private var disposable: DisposableObserver<List<Music>>? = null
    private var musics: List<Music>? = null
    private var musicsRepository: MusicsRepository = MusicsRepository(context!!, this)

    fun destroy() {
        if(!disposable!!.isDisposed) disposable!!.dispose()
        disposable = null
        context = null
    }

    fun loadMusics(token: String) {
        isProgress.set(true)
        isEmpty.set(true)
        isInfo.set(false)
        disposable  = musicsRepository.loadMusics(token)
    }

    override fun onError(message: String) {
        isProgress.set(false)
        infoMessage.set(message)
        isInfo.set(true)
    }

    override fun onComplete() {
        musicsListener?.onMusicsChanged(musics!!)
        isProgress.set(false)
        if (!musics?.isEmpty()!!){
            isEmpty.set(false)
        } else {
            infoMessage.set("Completou!")
            isInfo.set(true)
        }
    }

    override fun onSuccess(value: List<Music>?) {
        this.musics = value
        isProgress.set(false)
    }

    fun playMusicByIndex(idMusic: Int){
        idxMusicPlaying = idMusic
        playMusic()
    }

    private fun getUrlMusic(idxMusic: Int): String{
        return "${ServiceFactory.BASE_URL}:${ServiceFactory.PORT}/music?token=${Util.token(
            Calendar.getInstance().getTime())}&id=${musics!!.get(
            idxMusic
        ).id}"
    }

    private fun playMusic(){
        if (mediaPlayer.isPlaying){
            mediaPlayer.stop()
            mediaPlayer.reset()
        }
        mediaPlayer.setDataSource(getUrlMusic(idxMusicPlaying))
        mediaPlayer.prepareAsync()

        mediaPlayer.setOnPreparedListener { mp ->
            mp.start()
            id.set(musics!!.get(idxMusicPlaying).id)
            musicPlayingName.set(musics!!.get(idxMusicPlaying).title)
            musicPlayingArtist.set(musics!!.get(idxMusicPlaying).artist)
            musicAlbum.set(musics!!.get(idxMusicPlaying).album)
            musicYear.set(musics!!.get(idxMusicPlaying).year)
            musicGenre.set(musics!!.get(idxMusicPlaying).genre)
            isPlaying.set(true)
            maxProgress.set(mp.duration / 1000)
            progress.set(0)

            val handler = Handler()
            handler.postDelayed(object : Runnable {
                override fun run() {
                    progress.set(mp.currentPosition / 1000)
                    musicTimer.set(String.format("%02d:%02d", mp.currentPosition / 60000, (mp.currentPosition % 60000)/1000))

                    handler.postDelayed(this, 1000)//1 sec delay
                }
            }, 0)
        }
    }

    fun onPlayPreviusMusic(v: View){
        if (idxMusicPlaying>0){
            idxMusicPlaying--
            playMusic()
        }
    }

    fun onPlayPauseMusic(v: View){
        if (mediaPlayer.isPlaying){
            mediaPlayer.pause()
            isPaused.set(true)
        }else{
            mediaPlayer.start()
            isPaused.set(false)
        }
    }

    fun onPlayNextMusic(v: View){
        if (idxMusicPlaying< musics!!.size-1){
            idxMusicPlaying++
            playMusic()
        }
    }

    companion object {
        @BindingAdapter("pictureCover")
        @JvmStatic
        fun loadImageCoverRound(view: ImageView, idMusic:Long) {
            Glide.with(view.context)
                .load("${ServiceFactory.BASE_URL}:${ServiceFactory.PORT}/music_cover?token=${Util.token(Calendar.getInstance().time)}&id=${idMusic}")
                .apply(RequestOptions().centerCrop())
                .error(R.drawable.ic_cover_default)
                .into(view)
        }

    }

}