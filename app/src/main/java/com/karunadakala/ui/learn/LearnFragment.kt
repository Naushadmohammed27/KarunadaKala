package com.karunadakala.ui.learn

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.fragment.app.Fragment
import com.karunadakala.R
import com.karunadakala.databinding.FragmentLearnBinding

class LearnFragment : Fragment() {

    private var _binding: FragmentLearnBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View {
        _binding = FragmentLearnBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setupSpinners()
        setupSubmitButton()
    }

    private fun setupSpinners() {
        val artForms = listOf(
            "-- Select Art Form --", "Yakshagana", "Bidriware",
            "Kinnal Toys Painting", "Dollu Kunitha", "Ilkal Weaving",
            "Ganjifa Cards", "Lambani Embroidery"
        )
        val districts = listOf(
            "-- Select District --", "Bengaluru Urban", "Udupi", "Bidar",
            "Koppal", "Bagalkot", "Dharwad", "Mysuru", "Shivamogga", "Belagavi"
        )

        binding.spinnerArt.adapter = ArrayAdapter(
            requireContext(), android.R.layout.simple_spinner_dropdown_item, artForms
        )
        binding.spinnerDistrict.adapter = ArrayAdapter(
            requireContext(), android.R.layout.simple_spinner_dropdown_item, districts
        )
    }

    private fun setupSubmitButton() {
        binding.btnSubmit.setOnClickListener {
            val art = binding.spinnerArt.selectedItem.toString()
            val name = binding.etName.text.toString().trim()
            val phone = binding.etPhone.text.toString().trim()
            val district = binding.spinnerDistrict.selectedItem.toString()

            // Validation
            when {
                art.startsWith("--") -> {
                    Toast.makeText(requireContext(), "Please select an art form", Toast.LENGTH_SHORT).show()
                }
                name.isEmpty() -> {
                    binding.etName.error = "Name is required"
                }
                phone.length != 10 -> {
                    binding.etPhone.error = "Enter valid 10-digit number"
                }
                district.startsWith("--") -> {
                    Toast.makeText(requireContext(), "Please select your district", Toast.LENGTH_SHORT).show()
                }
                else -> {
                    showSuccess()
                }
            }
        }

        binding.btnRegisterAnother.setOnClickListener {
            resetForm()
        }
    }

    private fun showSuccess() {
        binding.formCard.visibility = View.GONE
        binding.successCard.visibility = View.VISIBLE
    }

    private fun resetForm() {
        binding.formCard.visibility = View.VISIBLE
        binding.successCard.visibility = View.GONE
        binding.etName.text?.clear()
        binding.etPhone.text?.clear()
        binding.etEmail.text?.clear()
        binding.spinnerArt.setSelection(0)
        binding.spinnerDistrict.setSelection(0)
        binding.rgSchedule.check(R.id.rbWeekends)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
