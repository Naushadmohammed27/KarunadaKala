package com.karunadakala.ui.artdetail

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.karunadakala.data.DataRepository
import com.karunadakala.databinding.FragmentArtDetailBinding

class ArtDetailFragment : Fragment() {

    private var _binding: FragmentArtDetailBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View {
        _binding = FragmentArtDetailBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val artId = arguments?.getString("art_id") ?: return
        val art = DataRepository.getArtById(artId) ?: return

        binding.btnBack.setOnClickListener { findNavController().navigateUp() }
        binding.tvEmoji.text = art.emoji
        binding.tvArtName.text = art.name
        binding.tvCategory.text = art.category.replaceFirstChar { it.uppercase() }
        binding.tvRegion.text = "📍 ${art.region}"
        binding.tvFullDesc.text = art.fullDesc
        binding.tvHistory.text = art.history
        binding.tvVideoTitle.text = art.videoTitle

        if (art.hasGiTag) {
            binding.tvGiTag.visibility = View.VISIBLE
            binding.tvGiTag.text = "✓ GI Tagged"
        } else {
            binding.tvGiTag.visibility = View.GONE
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
