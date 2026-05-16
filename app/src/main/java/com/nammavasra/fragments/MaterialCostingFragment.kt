package com.nammavasra.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.nammavasra.R
import com.nammavasra.databinding.FragmentMaterialCostingBinding

class MaterialCostingFragment : Fragment() {
    private var _binding: FragmentMaterialCostingBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentMaterialCostingBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        
        binding.btnCalculate.setOnClickListener {
            calculatePrice()
        }
    }

    private fun calculatePrice() {
        val material = binding.etMaterialPrice.text.toString().toDoubleOrNull() ?: 0.0
        val zari = binding.etZariPrice.text.toString().toDoubleOrNull() ?: 0.0
        val hours = binding.etLaborHours.text.toString().toIntOrNull() ?: 0
        
        // Logical Formula: (Material + Zari + (Labor Hours * Rate)) + Profit Margin
        // Assumed Labor Rate: ₹150/hour for skilled weaving
        val laborRate = 150.0 
        val cost = material + zari + (hours * laborRate)
        val suggestedPrice = cost * 1.35 // 35% margin to ensure weaver profit

        binding.tvResultPrice.text = getString(R.string.price_format, suggestedPrice)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}