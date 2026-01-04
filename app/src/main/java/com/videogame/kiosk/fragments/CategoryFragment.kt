package com.videogame.kiosk.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.videogame.kiosk.R
import com.videogame.kiosk.databinding.FragmentCategoryBinding

class CategoryFragment : Fragment() {
    
    private var _binding: FragmentCategoryBinding? = null
    private val binding get() = _binding!!
    
    companion object {
        private const val ARG_CATEGORY = "category"
        
        fun newInstance(category: String): CategoryFragment {
            val fragment = CategoryFragment()
            val args = Bundle()
            args.putString(ARG_CATEGORY, category)
            fragment.arguments = args
            return fragment
        }
    }
    
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentCategoryBinding.inflate(inflater, container, false)
        return binding.root
    }
    
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        
        val category = arguments?.getString(ARG_CATEGORY) ?: ""
        binding.categoryTitle.text = category
        
        binding.backButton.setOnClickListener {
            requireActivity().onBackPressed()
        }
        
        binding.cartButton.setOnClickListener {
            (activity as? com.videogame.kiosk.MainActivity)?.navigateToCart()
        }
        
        setupSubcategories(category)
    }
    
    private fun setupSubcategories(category: String) {
        val subcategories = when (category) {
            "PlayStation" -> listOf(
                "PlayStation Portable", "PlayStation Vita", 
                "PlayStation 2", "PlayStation 3", "PlayStation 4"
            )
            "XBOX" -> listOf("XBOX", "XBOX 360", "XBOX 360 Kinect")
            "Nintendo" -> listOf(
                "Nintendo DS", "Nintendo 3DS", "Nintendo GameCube",
                "Nintendo Wii", "Nintendo WiiU", "Nintendo Switch"
            )
            else -> emptyList()
        }
        
        binding.subcategory1.text = subcategories.getOrElse(0) { "" }
        binding.subcategory2.text = subcategories.getOrElse(1) { "" }
        binding.subcategory3.text = subcategories.getOrElse(2) { "" }
        binding.subcategory4.text = subcategories.getOrElse(3) { "" }
        binding.subcategory5.text = subcategories.getOrElse(4) { "" }
        binding.subcategory6.text = subcategories.getOrElse(5) { "" }
        
        listOf(
            binding.subcategory1, binding.subcategory2, binding.subcategory3,
            binding.subcategory4, binding.subcategory5, binding.subcategory6
        ).forEachIndexed { index, button ->
            button.setOnClickListener {
                if (index < subcategories.size) {
                    (activity as? com.videogame.kiosk.MainActivity)?.navigateToGames(
                        category, 
                        subcategories[index]
                    )
                }
            }
            button.visibility = if (index < subcategories.size) View.VISIBLE else View.GONE
        }
    }
    
    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}