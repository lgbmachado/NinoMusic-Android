package com.nino.music.viewmodel

import android.content.Context
import androidx.databinding.ObservableField
import com.nino.music.models.Music
import com.nino.music.models.MusicServer
import com.nino.music.repositories.MusicServerRepository.MusicServerListener
import io.reactivex.observers.DisposableObserver

class MusicServerViewModel(var context: Context?, var musicServerListener: MusicServerListener) {

    var server: ObservableField<String> = ObservableField<String>("")

    private var disposable: DisposableObserver<List<MusicServer>>? = null

}