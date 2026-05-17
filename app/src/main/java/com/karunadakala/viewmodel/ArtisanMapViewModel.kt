package com.karunadakala.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.karunadakala.data.DataRepository
import com.karunadakala.model.Artisan

class ArtisanMapViewModel : ViewModel() {

    private val allArtisans = DataRepository.artisans

    private val _filteredArtisans = MutableLiveData<List<Artisan>>()
    val filteredArtisans: LiveData<List<Artisan>> = _filteredArtisans

    private var currentType = "All"
    private var artFormFilter: String? = null

    init {
        _filteredArtisans.value = allArtisans
    }

    fun setArtFormFilter(filter: String?) {
        artFormFilter = filter
        applyFilters()
    }

    fun filterByType(type: String) {
        currentType = type
        applyFilters()
    }

    private fun applyFilters() {
        var list = allArtisans
        if (currentType != "All") {
            list = list.filter { it.type.equals(currentType, ignoreCase = true) }
        }
        artFormFilter?.let { f ->
            list = list.filter { it.artForm.equals(f, ignoreCase = true) }
        }
        _filteredArtisans.value = list
    }
}
