package com.nino.music.views

import android.os.Bundle
import android.util.DisplayMetrics
import android.view.View
import android.view.ViewGroup
import androidx.appcompat.app.AppCompatActivity
import androidx.databinding.DataBindingUtil
import androidx.recyclerview.widget.LinearLayoutManager
import com.google.android.material.bottomsheet.BottomSheetBehavior
import com.nino.music.R
import com.nino.music.adapters.MusicAdapter
import com.nino.music.databinding.ActivityMusicsBinding
import com.nino.music.models.Music
import com.nino.music.utils.Util
import com.nino.music.viewmodel.MusicsViewModel
import java.util.Calendar.getInstance

class MusicsActivity : AppCompatActivity(), MusicsViewModel.MusicsListener {

    private lateinit var binding: ActivityMusicsBinding
    private lateinit var viewModel: MusicsViewModel
    private var bottomSheetBehavior: BottomSheetBehavior<*>? = null
    var adapter: MusicAdapter? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = DataBindingUtil.setContentView(this, R.layout.activity_musics)

        setupBinding()
        setupRecycleView()
        configBottonSheet()

        viewModel.loadMusics(Util.token(getInstance().getTime()))
    }

    private fun setupBinding() {
        viewModel   = MusicsViewModel(this, this)
        binding.vm  = viewModel
    }

    private fun setupRecycleView() {
        adapter = MusicAdapter { idxMusic: Int ->
            viewModel.playMusicByIndex(idxMusic)
        }
        binding.recyclerviewMusics.adapter = adapter
        binding.recyclerviewMusics.layoutManager = LinearLayoutManager(this)
    }

    override fun onMusicsChanged(musics: List<Music>) {
        adapter?.setMusics(musics)
        adapter?.notifyDataSetChanged()
    }

    private fun configBottonSheet() {
        val displayMetrics = DisplayMetrics()
        bottomSheetBehavior = BottomSheetBehavior.from<View>(binding.bottomSheet)
        val childLayoutParams: ViewGroup.LayoutParams = binding.bottomSheet.getLayoutParams()
        windowManager.defaultDisplay.getMetrics(displayMetrics)
        childLayoutParams.height = displayMetrics.heightPixels
        binding.bottomSheet.setLayoutParams(childLayoutParams)
        //bottomSheetBehavior.setDraggable(false)
    }
}