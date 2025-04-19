package com.nino.music.viewmodel

import android.content.Context
import android.view.View
import android.widget.ImageView
import androidx.databinding.BaseObservable
import androidx.databinding.BindingAdapter
import androidx.databinding.ObservableField
import com.bumptech.glide.Glide
import com.bumptech.glide.request.RequestOptions
import com.nino.music.R
import com.nino.music.models.Music
import com.nino.music.network.ServiceFactory
import com.nino.music.utils.Util
import java.util.*

class MusicItemViewModel(var context: Context, var music: Music, var clickListener: View.OnClickListener): BaseObservable() {

    var id: ObservableField<Long> = ObservableField(music.id)
    var title: ObservableField<String> = ObservableField(music.title)
    var artist: ObservableField<String> = ObservableField(music.artist)
    var album: ObservableField<String> = ObservableField(music.album)
    var genre: ObservableField<String> = ObservableField(music.genre)

    fun getMusicInfo(): String {
        return music.artist + " ♦ " + music.album  + " ♦ " + music.genre
    }

    fun onItemClick(view: View) {
        view.setOnClickListener(clickListener)
        view.callOnClick()
    }

    companion object {
        fun setMusic(musicItemViewModel: MusicItemViewModel, music: Music){
            musicItemViewModel.music = music
            musicItemViewModel.notifyChange()
        }

        @BindingAdapter("pictureCoverItem")
        @JvmStatic
        fun loadImageCoverRound(view: ImageView, idMusic:Long) {
            Glide.with(view.context)
                .load("${ServiceFactory.BASE_URL}:${ServiceFactory.PORT}/getCover/${idMusic}")
                .apply(RequestOptions().circleCrop())
                .error(R.drawable.ic_cover_default)
                .into(view)
        }

    }


}