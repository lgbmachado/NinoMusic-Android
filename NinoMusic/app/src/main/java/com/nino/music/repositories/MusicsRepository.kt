package com.nino.music.repositories

import android.content.Context
import com.nino.music.App
import com.nino.music.R
import com.nino.music.models.Music
import com.nino.music.network.ApiService
import com.nino.music.network.ServiceFactory
import io.reactivex.android.schedulers.AndroidSchedulers
import io.reactivex.observers.DisposableObserver

class MusicsRepository(var context: Context, var dataListener: MusicsListener) {

        interface MusicsListener {
            fun onError(message: String)
            fun onComplete()
            fun onSuccess(response: List<Music>?)
        }

        private var factory: ServiceFactory = ServiceFactory()
        private var api: ApiService = factory.provideApi()

        fun loadMusics(token : String): DisposableObserver<List<Music>>? {
            return api.getMusics(token)
                .observeOn(AndroidSchedulers.mainThread())
                .subscribeOn(App.instance?.defaultSubscribeScheduler())
                .subscribeWith(LongOperationObserver())
        }

        private inner class LongOperationObserver: DisposableObserver<List<Music>>() {

            override fun onComplete() {
                dataListener.onComplete()
            }

            override fun onError(e: Throwable?) {
                dataListener.onError(context?.getString(R.string.error_list_music))
            }

            override fun onNext(value: List<Music>?) {
                dataListener.onSuccess(value)
            }

        }

    }