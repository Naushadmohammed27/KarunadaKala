package com.karunadakala.ui.map

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import com.google.android.material.bottomsheet.BottomSheetDialogFragment
import com.karunadakala.databinding.BottomSheetArtisanProfileBinding
import com.karunadakala.model.Artisan

class ArtisanProfileBottomSheet : BottomSheetDialogFragment() {

    private var _binding: BottomSheetArtisanProfileBinding? = null
    private val binding get() = _binding!!
    private var artisan: Artisan? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        artisan = arguments?.getParcelable(ARG_ARTISAN)
    }

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = BottomSheetArtisanProfileBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        artisan?.let { data ->
            binding.name.text = data.name
            binding.artFormChip.text = data.artForm
            binding.typeChip.text = data.type
            binding.rating.rating = data.rating
            binding.experience.text = "${data.experience} experience"
            binding.address.text = data.address
            binding.workshopSchedule.text = data.workshopSchedule
            binding.description.text = data.description
            binding.giBadge.visibility = if (data.productsAvailable) View.VISIBLE else View.GONE

            binding.btnCall.setOnClickListener {
                startActivity(Intent(Intent.ACTION_DIAL, Uri.parse("tel:${data.phone}")))
            }
            binding.btnDirections.setOnClickListener {
                val uri = Uri.parse("google.navigation:q=${data.latitude},${data.longitude}")
                val intent = Intent(Intent.ACTION_VIEW, uri).apply {
                    setPackage("com.google.android.apps.maps")
                }
                startActivity(intent)
            }
        }
    }

    override fun onDestroyView() { super.onDestroyView(); _binding = null }

    companion object {
        private const val ARG_ARTISAN = "artisan"
        fun newInstance(artisan: Artisan) = ArtisanProfileBottomSheet().apply {
            arguments = Bundle().apply { putParcelable(ARG_ARTISAN, artisan) }
        }
    }
}
