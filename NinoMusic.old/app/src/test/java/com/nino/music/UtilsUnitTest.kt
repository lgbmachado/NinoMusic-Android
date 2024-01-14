package com.nino.music

import android.util.Log
import org.junit.Assert.*
import org.junit.Test
import java.text.ParseException
import java.text.SimpleDateFormat
import java.util.*

/**
 * Example local unit test, which will execute on the development machine (host).
 *
 * See [testing documentation](http://d.android.com/tools/testing).
 */
class UtilsUnitTest {
    @Test
    fun test_Token() {

        val simpleDateFormat = SimpleDateFormat("ddMMyyyyHHmmss")
        val any = try {
            val date: Date = simpleDateFormat.parse("31011966223000")

            assertEquals("166EFDB499690BD1F282E5663FF1C30EB455F1242359587AE7BEB1EAD51897E2FB6F64B69372D5B7", com.nino.music.utils.Util.token(date))
        } catch (ex: ParseException) {
            Log.v("Exception", ex.getLocalizedMessage())
        }
    }
}