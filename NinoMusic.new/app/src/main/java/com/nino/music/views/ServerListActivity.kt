package com.nino.music.views

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.content.Intent
import com.nino.music.R

class ServerListActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_server_list)

        val intent = Intent(this, MusicListActivity::class.java)
        startActivity(intent)
    }
}