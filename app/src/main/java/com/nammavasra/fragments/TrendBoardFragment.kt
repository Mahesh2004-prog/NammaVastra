package com.nammavasra.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.appcompat.app.AlertDialog
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.google.firebase.auth.FirebaseAuth
import com.nammavasra.R
import com.nammavasra.adapters.TrendAdapter
import com.nammavasra.databinding.FragmentTrendBoardBinding
import com.nammavasra.models.Trend

class TrendBoardFragment : Fragment() {
    private var _binding: FragmentTrendBoardBinding? = null
    private val binding get() = _binding!!
    private lateinit var auth: FirebaseAuth

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentTrendBoardBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        auth = FirebaseAuth.getInstance()

        setupLogout()
        setupTrendsRecyclerView()
    }

    private fun setupLogout() {
        binding.root.findViewById<View>(R.id.ivLogout)?.setOnClickListener {
            showLogoutConfirmation()
        }
    }

    private fun setupTrendsRecyclerView() {
        // Updated with reliable images matching the requested styles
        val trends = listOf(
            Trend(
                id = "1",
                title = "Beige Floral Organza",
                description = "Lightweight beige organza sarees with delicate floral prints are the perfect choice for summer daytime elegance.",
                imageUrl = "https://images.unsplash.com/photo-1617146053554-8ca95e49866c?q=80&w=1000&auto=format&fit=crop",
                colorPalette = listOf("#F5F5DC", "#D2B48C", "#FFF0F5", "#C1E1C1")
            ),
            Trend(
                id = "2",
                title = "Emerald Forest Weave",
                description = "Rich emerald greens with contrasting borders are trending for urban festive wear.",
                imageUrl = "https://images.unsplash.com/photo-1583391733956-3750e0ff4e8b?q=80&w=1000&auto=format&fit=crop",
                colorPalette = listOf("#004d40", "#800000", "#FFD700", "#1b5e20")
            ),
            Trend(
                id = "3",
                title = "Royal Navy Zari",
                description = "Midnight blue backgrounds with intricate silver floral motifs are capturing the luxury market.",
                imageUrl = "https://images.unsplash.com/photo-1590736704728-f4730bb30770?q=80&w=1000&auto=format&fit=crop",
                colorPalette = listOf("#0d47a1", "#C0C0C0", "#01579b", "#263238")
            ),
            Trend(
                id = "4",
                title = "Classic Black Ilkal",
                description = "The timeless black Ilkal saree with a traditional red and gold border remains a staple for cultural sophistication.",
                imageUrl = "https://images.unsplash.com/photo-1610030469949-43644208e6c4?q=80&w=1000&auto=format&fit=crop",
                colorPalette = listOf("#000000", "#B71C1C", "#DAA520", "#424242")
            ),
            Trend(
                id = "5",
                title = "Vibrant Yellow Silk",
                description = "Bright mustard yellow paired with royal blue contrast borders is the trending palette for festive morning poojas.",
                imageUrl = "https://images.unsplash.com/photo-1583391733975-2a133475736f?q=80&w=1000&auto=format&fit=crop",
                colorPalette = listOf("#FBC02D", "#0D47A1", "#1B5E20", "#B71C1C")
            )
        )

        val adapter = TrendAdapter(trends)
        binding.rvTrends.layoutManager = LinearLayoutManager(requireContext())
        binding.rvTrends.adapter = adapter
    }

    private fun showLogoutConfirmation() {
        AlertDialog.Builder(requireContext())
            .setTitle("Logout")
            .setMessage("Are you sure you want to log out?")
            .setPositiveButton("Logout") { _, _ ->
                auth.signOut()
                findNavController().navigate(R.id.loginFragment)
            }
            .setNegativeButton("Cancel", null)
            .show()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
