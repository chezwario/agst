package com.videogame.kiosk.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.GridLayoutManager
import com.videogame.kiosk.R
import com.videogame.kiosk.adapters.CategoryAdapter
import com.videogame.kiosk.databinding.FragmentHomeBinding
import com.videogame.kiosk.models.Category

class HomeFragment : Fragment() {
    
    private var _binding: FragmentHomeBinding? = null
    private val binding get() = _binding!!
    private lateinit var categoryAdapter: CategoryAdapter
    
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentHomeBinding.inflate(inflater, container, false)
        return binding.root
    }
    
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        
        val categories = listOf(
            Category("PlayStation", R.drawable.ic_playstation, listOf(
                "PlayStation Portable", "PlayStation Vita", 
                "PlayStation 2", "PlayStation 3", "PlayStation 4"
            )),
            Category("XBOX", R.drawable.ic_xbox, listOf(
                "XBOX", "XBOX 360", "XBOX 360 Kinect"
            )),
            Category("Nintendo", R.drawable.ic_nintendo, listOf(
                "Nintendo DS", "Nintendo 3DS", "Nintendo GameCube",
                "Nintendo Wii", "Nintendo WiiU", "Nintendo Switch"
            ))
        )
        
        categoryAdapter = CategoryAdapter(categories) { category ->
            (activity as? com.videogame.kiosk.MainActivity)?.navigateToCategory(category.name)
        }
        
        binding.categoriesRecyclerView.apply {
            layoutManager = GridLayoutManager(requireContext(), 3)
            adapter = categoryAdapter
        }
        
        binding.cartButton.setOnClickListener {
            (activity as? com.videogame.kiosk.MainActivity)?.navigateToCart()
        }
        
        binding.settingsButton.setOnClickListener {
            (activity as? com.videogame.kiosk.MainActivity)?.showBluetoothDevices()
        }
    }
    
    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
    
    companion object {
        fun newInstance() = HomeFragment()
    }
}