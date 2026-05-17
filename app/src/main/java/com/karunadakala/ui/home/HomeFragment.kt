package com.karunadakala.ui.home

import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.karunadakala.R
import com.karunadakala.data.DataRepository
import com.karunadakala.databinding.FragmentHomeBinding

class HomeFragment : Fragment() {

    private var _binding: FragmentHomeBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View {
        _binding = FragmentHomeBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setupArtisanList()
        setupEventPreview()
        setupSearch()
        setupArtChips()
        setupNotificationBell()
    }

    private fun setupArtisanList() {
        val adapter = ArtisanHomeAdapter(DataRepository.artisans.take(3)) { artisan ->
            // Open dial intent
            val intent = android.content.Intent(
                android.content.Intent.ACTION_DIAL,
                android.net.Uri.parse("tel:${artisan.phone}")
            )
            startActivity(intent)
        }
        binding.rvArtisans.layoutManager = LinearLayoutManager(requireContext())
        binding.rvArtisans.adapter = adapter
    }

    private fun setupEventPreview() {
        val adapter = EventPreviewAdapter(DataRepository.events.take(2)) {
            findNavController().navigate(R.id.navigation_events)
        }
        binding.rvEventPreview.layoutManager = LinearLayoutManager(requireContext())
        binding.rvEventPreview.adapter = adapter
    }

    private fun setupSearch() {
        binding.etSearch.addTextChangedListener(object : TextWatcher {
            override fun afterTextChanged(s: Editable?) {
                val query = s?.toString() ?: ""
                if (query.length >= 2) {
                    val (_, _) = DataRepository.searchAll(query)
                    // Navigate to explore with search results
                    val bundle = Bundle().apply { putString("search_query", query) }
                    findNavController().navigate(R.id.navigation_explore, bundle)
                }
            }
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
        })
    }

    private fun setupArtChips() {
        binding.chipYakshagana.setOnClickListener { navigateToArtDetail("yakshagana") }
        binding.chipKinnal.setOnClickListener { navigateToArtDetail("kinnal") }
        binding.chipBidriware.setOnClickListener { navigateToArtDetail("bidriware") }
        binding.chipDollu.setOnClickListener { navigateToArtDetail("dollu") }
        binding.chipIlkal.setOnClickListener { navigateToArtDetail("ilkal") }
    }

    private fun navigateToArtDetail(artId: String) {
        val bundle = Bundle().apply { putString("art_id", artId) }
        findNavController().navigate(R.id.action_home_to_artDetail, bundle)
    }

    private fun setupNotificationBell() {
        binding.btnNotification.setOnClickListener {
            findNavController().navigate(R.id.action_home_to_notifications)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
