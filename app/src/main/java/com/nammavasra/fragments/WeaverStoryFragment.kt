package com.nammavasra.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import coil.load
import com.nammavasra.databinding.FragmentWeaverStoryBinding

class WeaverStoryFragment : Fragment() {
    private var _binding: FragmentWeaverStoryBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentWeaverStoryBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        
        // Load a beautiful header image for the story
        binding.ivStoryHeader.load("https://images.pexels.com/photos/12313625/pexels-photo-12313625.jpeg?auto=compress&cs=tinysrgb&w=1200")
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}