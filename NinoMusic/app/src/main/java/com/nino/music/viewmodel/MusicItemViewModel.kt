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

    var idServer: ObservableField<Int> = ObservableField(music.idServer)
    var musicTitle: ObservableField<String> = ObservableField(music.musicTitle)
    var musicInfo: ObservableField<String> = ObservableField(music.artist + " ♦ " + music.year + " ♦ " + music.genre + " ♦ " + Util.secondsToTime(music.duration))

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