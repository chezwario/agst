package com.videogame.kiosk.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import com.videogame.kiosk.R
import com.videogame.kiosk.adapters.CartAdapter
import com.videogame.kiosk.databinding.FragmentCartBinding
import com.videogame.kiosk.models.CartItem

class CartFragment : Fragment() {
    
    private var _binding: FragmentCartBinding? = null
    private val binding get() = _binding!!
    private lateinit var cartAdapter: CartAdapter
    
    companion object {
        private const val ARG_CART_ITEMS = "cart_items"
        
        fun newInstance(cartItems: ArrayList<CartItem>): CartFragment {
            val fragment = CartFragment()
            val args = Bundle()
            args.putSerializable(ARG_CART_ITEMS, cartItems)
            fragment.arguments = args
            return fragment
        }
    }
    
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentCartBinding.inflate(inflater, container, false)
        return binding.root
    }
    
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        
        val cartItems = arguments?.getSerializable(ARG_CART_ITEMS) as? ArrayList<CartItem> ?: arrayListOf()
        
        cartAdapter = CartAdapter(cartItems) { updatedItems ->
            updateTotal(updatedItems)
        }
        
        binding.cartRecyclerView.apply {
            layoutManager = LinearLayoutManager(requireContext())
            adapter = cartAdapter
        }
        
        updateTotal(cartItems)
        
        binding.backButton.setOnClickListener {
            requireActivity().onBackPressed()
        }
        
        binding.clearCartButton.setOnClickListener {
            (activity as? com.videogame.kiosk.MainActivity)?.clearCart()
            requireActivity().onBackPressed()
        }
        
        binding.checkoutButton.setOnClickListener {
            if (cartItems.isNotEmpty()) {
                (activity as? com.videogame.kiosk.MainActivity)?.navigateToCheckout()
            }
        }
    }
    
    private fun updateTotal(items: List<CartItem>) {
        val total = items.sumOf { it.game.price * it.quantity }
        binding.totalAmount.text = String.format("%.2f€", total)
    }
    
    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}