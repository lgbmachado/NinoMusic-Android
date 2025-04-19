package com.nino.music.adapters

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

/**********************************************************************************************
 * MusicAdapter - classe adapter que define os itens do recycler-view que exibe as músicas.
 * HISTÓRICO
 * 30/09/2020 - Luiz Guilherme - Versão inicial.
 **********************************************************************************************/
class MusicAdapter constructor(val clickListener: (Int) -> Unit) : RecyclerView.Adapter<MusicAdapter.ViewHolder>() {

    private var musics: List<Music> = Collections.emptyList()

    /**********************************************************************************************
     * onCreateViewHolder - evento gerado ao criar o adapter.
     * @param parent - View pai do item.
     * @param viewType - Tipo da View.
     *********************************************************************************************/
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        var binding = DataBindingUtil.inflate<LayoutMusicItemBinding>(
            LayoutInflater.from(parent?.context),
            R.layout.layout_music_item,
            parent,
            false
        )
        return ViewHolder(binding)
    }

    /**********************************************************************************************
     * getItemCount - método de exibe a quantidade de itens a ser exibida.
     *********************************************************************************************/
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

    /**********************************************************************************************
     * onBindViewHolder - evento gerado ao exibir determinado item.
     * @param holder - Objeto que representa o ítem a ser exibido.
     * @param position - Índice do item na lista.
     *********************************************************************************************/
    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        createClickListener(position)?.let { holder.bind(musics.get(position), it) }
    }

    /**********************************************************************************************
     * createClickListener - método que cria o evento gerado ao selecionar algum item da lista.
     * @param eventId - Id do evento selecionado.
     *********************************************************************************************/
    private fun createClickListener(musicIdx: Int): View.OnClickListener? {
        return View.OnClickListener { view ->
            clickListener(musicIdx)
        }
    }

    /**********************************************************************************************
     * ViewHolder - classe local que define o ítem a ser exibido.
     * HISTÓRICO
     * 30/09/2020 - Luiz Guilherme - Versão inicial.
     **********************************************************************************************/
    class ViewHolder(var binding: LayoutMusicItemBinding) : RecyclerView.ViewHolder(binding.musicCardview) {

        /**********************************************************************************************
         * bind - método que associa determinado evento.
         * @param event - Evento selecionado.
         * @param clickListener - Listener que vai monitorar o evento.
         *********************************************************************************************/
        fun bind(music: Music, clickListener: View.OnClickListener) {
            if (binding.vm == null){
                binding.vm =  MusicItemViewModel(itemView.context, music, clickListener)
            } else {
                MusicItemViewModel.setMusic(binding.vm!!, music)
            }
        }
    }

}