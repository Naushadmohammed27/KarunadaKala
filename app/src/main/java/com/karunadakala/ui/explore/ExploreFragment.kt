package com.karunadakala.ui.explore

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.GridLayoutManager
import com.karunadakala.R
import com.karunadakala.data.DataRepository
import com.karunadakala.databinding.FragmentExploreBinding
import com.karunadakala.model.ArtForm

class ExploreFragment : Fragment() {

    private var _binding: FragmentExploreBinding? = null
    private val binding get() = _binding!!
    private lateinit var adapter: ArtGridAdapter
    private var currentFilter = "all"

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View {
        _binding = FragmentExploreBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setupGrid()
        setupFilters()

        // Check if coming with search query
        arguments?.getString("search_query")?.let { query ->
            val (arts, _) = DataRepository.searchAll(query)
            adapter.updateList(arts)
        }
    }

    private fun setupGrid() {
        adapter = ArtGridAdapter(DataRepository.artForms) { art ->
            navigateToDetail(art)
        }
        binding.rvArtsGrid.layoutManager = GridLayoutManager(requireContext(), 2)
        binding.rvArtsGrid.adapter = adapter
    }

    private fun navigateToDetail(art: ArtForm) {
        val bundle = Bundle().apply { putString("art_id", art.id) }
        findNavController().navigate(R.id.action_explore_to_artDetail, bundle)
    }

    private fun setupFilters() {
        val buttons = listOf(
            binding.btnFilterAll to "all",
            binding.btnFilterPerformance to "performance",
            binding.btnFilterCraft to "craft",
            binding.btnFilterMusic to "music"
        )

        buttons.forEach { (btn, filter) ->
            btn.setOnClickListener {
                currentFilter = filter
                buttons.forEach { (b, _) -> b.isSelected = false }
                btn.isSelected = true
                adapter.updateList(DataRepository.filterArtsByCategory(filter))
            }
        }

        binding.btnFilterAll.isSelected = true
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
