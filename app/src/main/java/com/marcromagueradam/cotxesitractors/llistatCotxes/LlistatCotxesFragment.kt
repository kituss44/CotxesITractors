package com.marcromagueradam.cotxesitractors.llistatCotxes

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.databinding.DataBindingUtil
import androidx.fragment.app.Fragment
import androidx.lifecycle.Observer
import androidx.lifecycle.ViewModelProvider
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.marcromagueradam.cotxesitractors.R
import com.marcromagueradam.cotxesitractors.databinding.FragmentLlistatCotxesBinding

class LlistatCotxesFragment : Fragment() {

    private lateinit var binding: FragmentLlistatCotxesBinding
    private lateinit var llistarViewModel: llistarCotxesViewModel

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = DataBindingUtil.inflate(
            inflater,
            R.layout.fragment_llistat_cotxes, container, false
        )

        llistarViewModel = ViewModelProvider(this).get(llistarCotxesViewModel::class.java)
        binding.recyclerViewCotxes.layoutManager = LinearLayoutManager(requireContext())

        // Deixem marcada l'opció que hi havia abans (per defecte: cotxes)
        if (llistarViewModel.mostraTractors) {
            binding.radioTractors.isChecked = true
        } else {
            binding.radioCotxes.isChecked = true
        }

        // Mostrem el llistat inicial
        llistarViewModel.llistar(requireContext(), llistarViewModel.mostraTractors)

        // Quan l'usuari canvia l'opció, tornem a carregar
        binding.radioGroupTipus.setOnCheckedChangeListener { _, checkedId ->
            val tractors = checkedId == R.id.radioTractors
            llistarViewModel.llistar(requireContext(), tractors)
        }

        llistarViewModel.llistat.observe(viewLifecycleOwner, Observer { vehicles ->
            binding.recyclerViewCotxes.adapter = CotxesAdapter(vehicles)
        })

        binding.buttonTornar.setOnClickListener {
            findNavController().navigate(R.id.action_llistatCotxesFragment_to_afegirCotxeFragment)
        }

        return binding.root
    }
}