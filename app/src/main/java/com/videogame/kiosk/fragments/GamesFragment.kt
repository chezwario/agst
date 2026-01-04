package com.videogame.kiosk.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.GridLayoutManager
import com.videogame.kiosk.GameAdapter
import com.videogame.kiosk.databinding.FragmentGamesBinding
import com.videogame.kiosk.models.Game

class GamesFragment : Fragment() {
    
    private var _binding: FragmentGamesBinding? = null
    private val binding get() = _binding!!
    private lateinit var gameAdapter: GameAdapter
    
    companion object {
        private const val ARG_CATEGORY = "category"
        private const val ARG_SUBCATEGORY = "subcategory"
        
        fun newInstance(category: String, subcategory: String): GamesFragment {
            val fragment = GamesFragment()
            val args = Bundle()
            args.putString(ARG_CATEGORY, category)
            args.putString(ARG_SUBCATEGORY, subcategory)
            fragment.arguments = args
            return fragment
        }
    }
    
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentGamesBinding.inflate(inflater, container, false)
        return binding.root
    }
    
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        
        val category = arguments?.getString(ARG_CATEGORY) ?: ""
        val subcategory = arguments?.getString(ARG_SUBCATEGORY) ?: ""
        
        binding.categoryTitle.text = "$category - $subcategory"
        
        // Configurer RecyclerView
        gameAdapter = GameAdapter(getGamesForSubcategory(category, subcategory)) { game ->
            (activity as? com.videogame.kiosk.MainActivity)?.addToCart(game)
        }
        
        binding.gamesRecyclerView.apply {
            layoutManager = GridLayoutManager(requireContext(), 2)
            adapter = gameAdapter
        }
        
        binding.backButton.setOnClickListener {
            requireActivity().onBackPressed()
        }
        
        binding.cartButton.setOnClickListener {
            (activity as? com.videogame.kiosk.MainActivity)?.navigateToCart()
        }
    }
    
    private fun getGamesForSubcategory(category: String, subcategory: String): List<Game> {
        // Données de démonstration
        return when (category) {
            "PlayStation" -> when (subcategory) {
                "PlayStation 4" -> listOf(
                    Game(1, "God of War", 39.99, "PS4", category, subcategory),
                    Game(2, "The Last of Us Part II", 49.99, "PS4", category, subcategory),
                    Game(3, "Spider-Man", 29.99, "PS4", category, subcategory),
                    Game(4, "Horizon Zero Dawn", 19.99, "PS4", category, subcategory)
                )
                "PlayStation 3" -> listOf(
                    Game(5, "The Last of Us", 14.99, "PS3", category, subcategory),
                    Game(6, "Uncharted 3", 9.99, "PS3", category, subcategory)
                )
                else -> emptyList()
            }
            "XBOX" -> when (subcategory) {
                "XBOX 360" -> listOf(
                    Game(7, "Halo 3", 14.99, "XBOX 360", category, subcategory),
                    Game(8, "Gears of War", 9.99, "XBOX 360", category, subcategory)
                )
                else -> emptyList()
            }
            "Nintendo" -> when (subcategory) {
                "Nintendo Switch" -> listOf(
                    Game(9, "The Legend of Zelda", 49.99, "Switch", category, subcategory),
                    Game(10, "Super Mario Odyssey", 44.99, "Switch", category, subcategory)
                )
                else -> emptyList()
            }
            else -> emptyList()
        }
    }
    
    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}