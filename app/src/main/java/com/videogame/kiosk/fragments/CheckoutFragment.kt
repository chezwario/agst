package com.videogame.kiosk.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import com.videogame.kiosk.R
import com.videogame.kiosk.databinding.FragmentCheckoutBinding
import com.videogame.kiosk.models.CartItem

class CheckoutFragment : Fragment() {
    
    private var _binding: FragmentCheckoutBinding? = null
    private val binding get() = _binding!!
    
    companion object {
        private const val ARG_CART_ITEMS = "cart_items"
        
        fun newInstance(cartItems: ArrayList<CartItem>): CheckoutFragment {
            val fragment = CheckoutFragment()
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
        _binding = FragmentCheckoutBinding.inflate(inflater, container, false)
        return binding.root
    }
    
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        
        val cartItems = arguments?.getSerializable(ARG_CART_ITEMS) as? ArrayList<CartItem> ?: arrayListOf()
        val total = cartItems.sumOf { it.game.price * it.quantity }
        
        binding.totalAmount.text = String.format("%.2f€", total)
        
        binding.backButton.setOnClickListener {
            requireActivity().onBackPressed()
        }
        
        binding.printReceiptButton.setOnClickListener {
            if (cartItems.isNotEmpty()) {
                (activity as? com.videogame.kiosk.MainActivity)?.printReceipt(cartItems, total)
                (activity as? com.videogame.kiosk.MainActivity)?.clearCart()
                Toast.makeText(requireContext(), "Achat confirmé et ticket imprimé!", Toast.LENGTH_LONG).show()
                requireActivity().onBackPressed()
            }
        }
        
        binding.cancelButton.setOnClickListener {
            requireActivity().onBackPressed()
        }
    }
    
    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}