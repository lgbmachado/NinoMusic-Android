package com.nino.music.repositories

import android.content.Context
import com.nino.music.App
import com.nino.music.R
import com.nino.music.models.Music
import com.nino.music.models.MusicServer
import com.nino.music.network.ApiService
import com.nino.music.network.ServiceFactory
import io.reactivex.android.schedulers.AndroidSchedulers
import io.reactivex.observers.DisposableObserver
import java.net.InetAddress
import java.net.NetworkInterface
import java.net.SocketException
import kotlin.collections.iterator

class MusicServerRepository(var context: Context, var serverListener: MusicServerListener) {

    interface MusicServerListener {
        fun onError(message: String)
        fun onComplete()
        fun onSuccess(response: MusicServer?)
    }

    private var factory: ServiceFactory = ServiceFactory()
    private var api: ApiService = factory.provideApi()

    fun getLocalIPAddress(): String? {
        try {
            val interfaces = NetworkInterface.getNetworkInterfaces()
            for (iface in interfaces) {
                val addresses = iface.inetAddresses
                for (addr in addresses) {
                    if (!addr.isLoopbackAddress && addr.hostAddress.indexOf(':') < 0) {
                        return addr.hostAddress
                    }
                }
            }
        } catch (e: SocketException) {
            e.printStackTrace()
        }
        return null
    }

    fun pingAllIPsInSubnet(subnet: String, startHost: Int = 1, endHost: Int = 254) {

        for (i in startHost..endHost) {
            val host = "$subnet.$i"
            Thread {
                try {
                    val addr = InetAddress.getByName(host)
                    if (addr.isReachable(100)) {  // Timeout de 100ms
                        println("Host ativo: $host")

                    }
                } catch (e: Exception) {
                    println("Erro com $host: ${e.message}")
                }
            }.start()
        }
    }

    fun loadServers(): List<MusicServer> {
        val subnet = "192.168.15.0"
        val startHost = 1
        val endHost = 254
        val listServers = List<MusicServer>()

        for (i in startHost..endHost) {
            val host = "$subnet.$i"
            Thread {
                try {
                    val addr = InetAddress.getByName(host)
                    if (addr.isReachable(100)) {  
                        val server = api.getServerInfo(host)
                        println("Dados servidor: ${server}")
                    }
                } catch (e: Exception) {
                    println("Erro com $host: ${e.message}")
                }
            }.start()
        }

        return listServers
    }

    fun loadServers(): DisposableObserver<List<MusicServer>>? {
        return api.getMusics()
            .observeOn(AndroidSchedulers.mainThread())
            .subscribeOn(App.instance?.defaultSubscribeScheduler())
            .subscribeWith(LongOperationObserver())
    }

    fun loadServerInfo(): DisposableObserver<MusicServer>? {
        return api.getServerInfo()
            .observeOn(AndroidSchedulers.mainThread())
            .subscribeOn(App.Companion.instance?.defaultSubscribeScheduler())
            .subscribeWith(LongOperationObserver())
    }

    private inner class LongOperationObserver: DisposableObserver<MusicServer>() {

        override fun onComplete() {
            serverListener.onComplete()
        }

        override fun onError(e: Throwable?) {
            serverListener.onError(context?.getString(R.string.error_server_music_data).toString())
        }

        override fun onNext(value: MusicServer?) {
            serverListener.onSuccess(value)
        }

    }
}