package com.marcromagueradam.cotxesitractors.afegirCotxe

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.databinding.DataBindingUtil
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import androidx.navigation.fragment.findNavController
import com.marcromagueradam.cotxesitractors.R
import com.marcromagueradam.cotxesitractors.databinding.FragmentAfegirCotxeBinding

class AfegirCotxeFragment : Fragment() {

    private lateinit var binding: FragmentAfegirCotxeBinding
    private lateinit var afegirCotxeViewmodel: afegirCotxeViewModel

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = DataBindingUtil.inflate(
            inflater,
            R.layout.fragment_afegir_cotxe, container, false
        )
        afegirCotxeViewmodel =
            ViewModelProvider(this).get(afegirCotxeViewModel::class.java)

        binding.buttonInsert.setOnClickListener {
            val marca = binding.editTextMarca.text.toString()
            val any = binding.editTextAny.text.toString().toIntOrNull()
            val combustible = binding.editTextCombustible.text.toString()
            val cavalls = binding.editTextCavalls.text.toString().toIntOrNull()
            val esTractor = binding.checkBoxTractor.isChecked

            if (marca.isNotBlank() && combustible.isNotBlank() && any != null && cavalls != null) {
                afegirCotxeViewmodel.nouVehicle(
                    requireContext(), any, combustible, marca, cavalls, esTractor
                )
                val missatge = if (esTractor) "Tractor afegit" else "Cotxe afegit"
                Toast.makeText(requireContext(), missatge, Toast.LENGTH_SHORT).show()
                binding.editTextMarca.text.clear()
                binding.editTextAny.text.clear()
                binding.editTextCombustible.text.clear()
                binding.editTextCavalls.text.clear()
                binding.checkBoxTractor.isChecked = false
            } else {
                Toast.makeText(requireContext(), "Omple tots els camps", Toast.LENGTH_SHORT).show()
            }
        }

        binding.buttonGoToLlistar.setOnClickListener {
            findNavController().navigate(R.id.action_afegirCotxeFragment_to_llistatCotxesFragment)
        }

        return binding.root
    }
}