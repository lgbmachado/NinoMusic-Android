package com.nino.music.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.databinding.DataBindingUtil
import androidx.recyclerview.widget.RecyclerView
import com.nino.music.R
import com.nino.music.databinding.LayoutMusicItemBinding
import com.nino.music.models.Music
import com.nino.music.viewmodel.MusicItemViewModel
import java.util.*

class MusicAdapter constructor(val clickListener: (Int) -> Unit) : RecyclerView.Adapter<ViewHolder>(){

    private var musics: List<Music> = Collections.emptyList()

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        var binding = DataBindingUtil.inflate<LayoutMusicItemBinding>(
            LayoutInflater.from(parent?.context),
            R.layout.layout_music_item,
            parent,
            false
        )
        return ViewHolder(binding)
    }

    override fun getItemCount(): Int {
        return musics.size
    }

    fun setMusics(musics: List<Music>) {
        this.musics = musics
    }

    override fun getItemId(position: Int): Long {
        return position.toLong()
    }

    override fun getItemViewType(position: Int): Int {
        return position
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        createClickListener(position)?.let { holder.bind(musics.get(position), it) }
    }

    private fun createClickListener(musicIdx: Int): View.OnClickListener? {
        return View.OnClickListener { view ->
            clickListener(musicIdx)
        }
    }
}

class ViewHolder(var binding: LayoutMusicItemBinding) : RecyclerView.ViewHolder(binding.musicCardview) {

    fun bind(music: Music, clickListener: View.OnClickListener) {
        if (binding.vm == null) {
            binding.vm = MusicItemViewModel(itemView.context, music, clickListener)
        } else {
            MusicItemViewModel.setMusic(binding.vm!!, music)
        }
    }
}