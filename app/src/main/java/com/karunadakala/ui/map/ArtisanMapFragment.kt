package com.karunadakala.ui.map

import android.Manifest
import android.content.Intent
import android.content.pm.PackageManager
import android.net.Uri
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.activity.result.contract.ActivityResultContracts
import androidx.core.content.ContextCompat
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.recyclerview.widget.LinearLayoutManager
import com.google.android.gms.maps.CameraUpdateFactory
import com.google.android.gms.maps.GoogleMap
import com.google.android.gms.maps.OnMapReadyCallback
import com.google.android.gms.maps.SupportMapFragment
import com.google.android.gms.maps.model.BitmapDescriptorFactory
import com.google.android.gms.maps.model.LatLng
import com.google.android.gms.maps.model.MarkerOptions
import com.google.android.material.chip.Chip
import com.karunadakala.R
import com.karunadakala.databinding.FragmentArtisanMapBinding
import com.karunadakala.model.Artisan
import com.karunadakala.ui.adapters.ArtisanListAdapter
import com.karunadakala.viewmodel.ArtisanMapViewModel

class ArtisanMapFragment : Fragment(), OnMapReadyCallback {

    private var _binding: FragmentArtisanMapBinding? = null
    private val binding get() = _binding!!
    private val viewModel: ArtisanMapViewModel by viewModels()
    private var googleMap: GoogleMap? = null

    private val requestPermissionLauncher = registerForActivityResult(
        ActivityResultContracts.RequestMultiplePermissions()
    ) { permissions ->
        if (permissions[Manifest.permission.ACCESS_FINE_LOCATION] == true ||
            permissions[Manifest.permission.ACCESS_COARSE_LOCATION] == true) {
            enableMyLocation()
        }
    }

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentArtisanMapBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val mapFragment = childFragmentManager.findFragmentById(R.id.map) as SupportMapFragment
        mapFragment.getMapAsync(this)

        setupBottomSheet()
        setupFilters()
    }

    private fun setupBottomSheet() {
        val adapter = ArtisanListAdapter(
            onItemClick = { artisan ->
                googleMap?.animateCamera(
                    CameraUpdateFactory.newLatLngZoom(LatLng(artisan.latitude, artisan.longitude), 12f)
                )
                showArtisanProfile(artisan)
            },
            onCallClick = { artisan -> makeCall(artisan.phone) }
        )
        binding.rvArtisans.layoutManager = LinearLayoutManager(context)
        binding.rvArtisans.adapter = adapter

        viewModel.filteredArtisans.observe(viewLifecycleOwner) { artisans ->
            adapter.submitList(artisans)
            if (googleMap != null) {
                updateMarkers(artisans)
            }
            binding.artisanCountBadge.text = artisans.size.toString()
        }
    }

    private fun setupFilters() {
        binding.chipGroupMapFilters.setOnCheckedStateChangeListener { group, checkedIds ->
            val chip = group.findViewById<Chip>(checkedIds.firstOrNull() ?: View.NO_ID)
            val type = when (chip?.id) {
                R.id.chip_workshops    -> "WORKSHOP"
                R.id.chip_performances -> "PERFORMANCE"
                R.id.chip_artisans     -> "ARTISAN"
                R.id.chip_shops        -> "SHOP"
                else -> "All"
            }
            viewModel.filterByType(type)
        }
    }

    override fun onMapReady(map: GoogleMap) {
        googleMap = map
        googleMap?.uiSettings?.isZoomControlsEnabled = true
        googleMap?.moveCamera(CameraUpdateFactory.newLatLngZoom(LatLng(14.5, 75.7), 7f))

        checkLocationPermissions()
        viewModel.filteredArtisans.value?.let { updateMarkers(it) }

        googleMap?.setOnInfoWindowClickListener { marker ->
            (marker.tag as? Artisan)?.let { showArtisanProfile(it) }
        }
    }

    private fun updateMarkers(artisans: List<Artisan>) {
        googleMap?.clear()
        artisans.forEach { artisan ->
            val markerColor = when (artisan.type) {
                "WORKSHOP"    -> BitmapDescriptorFactory.HUE_YELLOW
                "PERFORMANCE" -> BitmapDescriptorFactory.HUE_RED
                "ARTISAN"     -> BitmapDescriptorFactory.HUE_ORANGE
                "SHOP"        -> BitmapDescriptorFactory.HUE_GREEN
                else          -> BitmapDescriptorFactory.HUE_RED
            }
            val marker = googleMap?.addMarker(
                MarkerOptions()
                    .position(LatLng(artisan.latitude, artisan.longitude))
                    .title(artisan.name)
                    .snippet(artisan.artForm)
                    .icon(BitmapDescriptorFactory.defaultMarker(markerColor))
            )
            marker?.tag = artisan
        }
    }

    private fun checkLocationPermissions() {
        if (ContextCompat.checkSelfPermission(requireContext(),
                Manifest.permission.ACCESS_FINE_LOCATION) == PackageManager.PERMISSION_GRANTED) {
            enableMyLocation()
        } else {
            requestPermissionLauncher.launch(arrayOf(
                Manifest.permission.ACCESS_FINE_LOCATION,
                Manifest.permission.ACCESS_COARSE_LOCATION
            ))
        }
    }

    private fun enableMyLocation() {
        try { googleMap?.isMyLocationEnabled = true } catch (e: SecurityException) { }
    }

    private fun showArtisanProfile(artisan: Artisan) {
        ArtisanProfileBottomSheet.newInstance(artisan)
            .show(childFragmentManager, "ArtisanProfile")
    }

    private fun makeCall(phone: String) {
        val intent = Intent(Intent.ACTION_DIAL, Uri.parse("tel:$phone"))
        startActivity(intent)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
