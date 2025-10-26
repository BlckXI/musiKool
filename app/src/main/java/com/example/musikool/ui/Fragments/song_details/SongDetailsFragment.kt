package com.example.musikool.ui.Fragments.song_details

import android.graphics.Color
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.musikool.Adapters.CompassAdapter
import com.example.musikool.Entities.Compass
import com.example.musikool.Entities.Song
import com.example.musikool.Repositories.SongRepository
import com.example.musikool.databinding.FragmentSongDetailsBinding
import kotlinx.coroutines.launch

class SongDetailsFragment : Fragment() {

    private var _binding: FragmentSongDetailsBinding? = null
    // This property is only valid between onCreateView and onDestroyView.

    private val binding get() = _binding!!

    private lateinit var songRepository: SongRepository
    private lateinit var compassAdapter: CompassAdapter


    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle? ): View {

        _binding = FragmentSongDetailsBinding.inflate(inflater, container, false)

        val songName = arguments?.getString("song_title") ?: "Canción"
        (requireActivity() as AppCompatActivity).supportActionBar?.title = songName

        val view = binding.root

        var songId =arguments?.getInt("song_id") ?: -1
        binding.compassesList.layoutManager = LinearLayoutManager(requireContext())

        songRepository = SongRepository(requireContext())

        getSongAPI(songId)

        return view
    }

    private fun getSongAPI(songId : Int) {
        viewLifecycleOwner.lifecycleScope.launch{
            binding.progressBar.root.visibility = View.VISIBLE
            binding.layoutFragmentDetails.visibility = View.GONE
            binding.emptyStateContainer.root.visibility = View.GONE

            songRepository.getSong( songId, include = "artist,genre,compasses.musicalNotes.rhythmicFigure,metric,scale") { result ->
                requireActivity().runOnUiThread {
                    if (_binding == null || !isAdded) return@runOnUiThread
                    binding.progressBar.root.visibility = View.GONE

                    result.onSuccess {
                            response ->
                        if(response == null){
                            binding.emptyStateContainer.root.visibility = View.VISIBLE
                            binding.layoutFragmentDetails.visibility = View.GONE
                        }else{
                            showSong(response)
                            showCompasses(response.compasses ?: emptyList())
                            binding.emptyStateContainer.root.visibility = View.GONE
                            binding.layoutFragmentDetails.visibility = View.VISIBLE
                        }

                    }
                    result.onFailure { error ->
                        Toast.makeText(requireContext(), "Error: ${error.message}", Toast.LENGTH_SHORT).show()
                        binding.emptyStateContainer.root.visibility = View.VISIBLE
                    }
                }
            }
        }

    }

    private fun showSong(song: Song){
        binding.viewUserColorLayout.setBackgroundColor(Color.parseColor(song.user?.color))
        binding.viewGenreColorLayout.setBackgroundColor(Color.parseColor(song.musical_genre?.color))
        binding.txtSongName.text = song.title ?: "Sin título"
        binding.txtUserName.text = song.user?.name ?: "Desconocido"
        binding.txtSongGenre.text = "Género: ${song.musical_genre?.name}" ?: "Sin género"
        binding.txtSongScale.text = "Escala: ${song.song_scale?.name}" ?: "Sin escala"
        binding.txtSongMetric.text = "Métrica: ${song.song_metric?.name}" ?: "Sin métrica"
        binding.txtSongBPM.text = "Velocidad: ${song.bpm} BPM" ?: "—"
    }
    private fun showCompasses(compassList: List<Compass>) {
        binding.compassProgressBar.root.visibility = View.VISIBLE

        compassAdapter = CompassAdapter(compassList)
        binding.compassesList.adapter = compassAdapter
        binding.compassesList.visibility = View.VISIBLE

        if (compassList.isEmpty()) {
            binding.compassEmptyStateContainer.root.visibility = View.VISIBLE
            binding.compassesList.visibility = View.GONE
        } else {
            binding.compassEmptyStateContainer.root.visibility = View.GONE
            binding.compassesList.visibility = View.VISIBLE
        }

        binding.compassProgressBar.root.visibility = View.GONE
    }


    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}