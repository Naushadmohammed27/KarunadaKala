package com.karunadakala.ui.events

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.view.ViewGroup.LayoutParams.MATCH_PARENT
import android.view.ViewGroup.LayoutParams.WRAP_CONTENT
import android.widget.LinearLayout
import android.widget.TextView
import androidx.cardview.widget.CardView
import androidx.core.content.ContextCompat
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import com.karunadakala.R
import com.karunadakala.data.DataRepository
import com.karunadakala.databinding.FragmentEventsBinding

class EventsFragment : Fragment() {

    private var _binding: FragmentEventsBinding? = null
    private val binding get() = _binding!!
    private lateinit var adapter: EventsAdapter

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View {
        _binding = FragmentEventsBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setupList()
        setupFilters()
    }

    private fun setupList() {
        adapter = EventsAdapter(DataRepository.events)
        binding.rvEvents.layoutManager = LinearLayoutManager(requireContext())
        binding.rvEvents.adapter = adapter
    }

    private fun setupFilters() {
        binding.btnFilterAll.isSelected = true

        binding.btnFilterAll.setOnClickListener {
            setActiveFilter(it as android.widget.Button)
            adapter.updateList(DataRepository.filterEventsByType("all"))
        }
        binding.btnFilterPerformance.setOnClickListener {
            setActiveFilter(it as android.widget.Button)
            adapter.updateList(DataRepository.filterEventsByType("performance"))
        }
        binding.btnFilterWorkshop.setOnClickListener {
            setActiveFilter(it as android.widget.Button)
            adapter.updateList(DataRepository.filterEventsByType("workshop"))
        }
        binding.btnFilterFree.setOnClickListener {
            setActiveFilter(it as android.widget.Button)
            adapter.updateList(DataRepository.filterEventsByType("free"))
        }
    }

    private fun setActiveFilter(activeBtn: android.widget.Button) {
        listOf(binding.btnFilterAll, binding.btnFilterPerformance,
            binding.btnFilterWorkshop, binding.btnFilterFree).forEach {
            it.isSelected = false
        }
        activeBtn.isSelected = true
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
