package com.karunadakala.ui.map

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import com.karunadakala.data.DataRepository
import com.karunadakala.databinding.FragmentMapBinding

class MapFragment : Fragment() {

    private var _binding: FragmentMapBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View {
        _binding = FragmentMapBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setupArtisanCards()
        setupMapPins()
    }

    private fun setupMapPins() {
        // Add emoji pins to the Karnataka map visual - Wait for layout to get dimensions
        binding.mapContainer.post {
            if (_binding == null) return@post
            val mapContainer = binding.mapPinsContainer
            mapContainer.removeAllViews()

            val parentWidth = binding.mapContainer.width
            val parentHeight = binding.mapContainer.height

            if (parentWidth <= 0 || parentHeight <= 0) return@post

            DataRepository.artisans.forEach { artisan ->
                val pin = android.widget.TextView(requireContext()).apply {
                    text = artisan.emoji
                    textSize = 24f
                    val params = android.widget.FrameLayout.LayoutParams(
                        android.widget.FrameLayout.LayoutParams.WRAP_CONTENT,
                        android.widget.FrameLayout.LayoutParams.WRAP_CONTENT
                    )
                    params.leftMargin = (artisan.lngPercent * parentWidth / 100)
                    params.topMargin = (artisan.latPercent * parentHeight / 100)
                    layoutParams = params
                    setOnClickListener {
                        scrollToArtisan(artisan.id)
                    }
                }
                mapContainer.addView(pin)
            }
        }
    }

    private fun setupArtisanCards() {
        val adapter = ArtisanCardAdapter(DataRepository.artisans) { artisan ->
            val intent = Intent(Intent.ACTION_DIAL, Uri.parse("tel:${artisan.phone}"))
            startActivity(intent)
        }
        binding.rvArtisanCards.layoutManager = LinearLayoutManager(requireContext())
        binding.rvArtisanCards.adapter = adapter
    }

    private fun scrollToArtisan(id: String) {
        val index = DataRepository.artisans.indexOfFirst { it.id == id }
        if (index >= 0) {
            binding.rvArtisanCards.smoothScrollToPosition(index)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
