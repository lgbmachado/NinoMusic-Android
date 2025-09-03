package com.nino.music.utils

import okhttp3.internal.and
import java.security.MessageDigest
import java.security.NoSuchAlgorithmException
import java.text.DateFormat
import java.text.SimpleDateFormat
import java.util.*

object Util {
    private const val KEY1 = "1k4L6MFl54LFm65LgFM4z"
    private const val KEY2 = "F345i5M34tm3tK365k3m3"

    fun token_ (now: Date): String {
        val dateFormat: DateFormat = SimpleDateFormat("yyyyMMddHHmm")
        dateFormat.timeZone = TimeZone.getTimeZone("Brazil/East")

        //Calcula o token a partir da data/hora recebida como parâmetro
        val cal = Calendar.getInstance()
        cal.setTime(now)
        val token1 = getSha1(getMd5(KEY1 + dateFormat.format(cal.time) + KEY2))

        //Calcula o token a partir da data/hora recebida como parâmetro mais 1 minuto
        cal.add(Calendar.MINUTE, 1)
        val token2 = getSha1(getMd5(KEY1 + dateFormat.format(cal.time) + KEY2))
        return token1 + token2
    }

    fun getMd5(input: String): String {
        var hash = ""
        try {
            val messageDigestMd5 = MessageDigest.getInstance("MD5")
            val md5Bytes = messageDigestMd5.digest(input.toByteArray())
            val md5 = StringBuilder()
            for (md5Byte in md5Bytes) {
                if (md5Byte < 0) {
                    md5.append(String.format("%02X", md5Byte and 0xFF))
                } else {
                    md5.append(String.format("%02X", md5Byte))
                }
            }
            hash = md5.toString().toUpperCase()
        } catch (e: NoSuchAlgorithmException) {
            e.printStackTrace()
        }
        return hash
    }

    fun getSha1(input: String): String {
        var hash = ""
        try {
            val messageDigestSha1 = MessageDigest.getInstance("SHA-1")
            val sha1Bytes = messageDigestSha1.digest(input.toByteArray())
            val sha1 = StringBuilder()
            for (sha1Byte in sha1Bytes) {
                if (sha1Byte < 0) {
                    sha1.append(String.format("%02X", sha1Byte and 0xFF))
                } else {
                    sha1.append(String.format("%02X", sha1Byte))
                }
            }
            hash = sha1.toString().toUpperCase()
        } catch (e: NoSuchAlgorithmException) {
            e.printStackTrace()
        }
        return hash
    }

    fun secondsToTime(seconds: Int): String {
        val hour = seconds / 3600
        val minute = seconds / 60 % 60
        val second = seconds % 60

        if (hour > 0) {
            return "${"%02d".format(hour)}:${"%02d".format(minute)}:${"%02d".format(second)}"
        } else {
            return "${"%02d".format(minute)}:${"%02d".format(second)}"
        }
    }
}