package com.videogame.kiosk.adapters

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.videogame.kiosk.databinding.ItemCartBinding
import com.videogame.kiosk.models.CartItem

class CartAdapter(
    private val cartItems: List<CartItem>,
    private val onQuantityChanged: (List<CartItem>) -> Unit
) : RecyclerView.Adapter<CartAdapter.CartViewHolder>() {
    
    inner class CartViewHolder(val binding: ItemCartBinding) : RecyclerView.ViewHolder(binding.root)
    
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CartViewHolder {
        val binding = ItemCartBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return CartViewHolder(binding)
    }
    
    override fun onBindViewHolder(holder: CartViewHolder, position: Int) {
        val cartItem = cartItems[position]
        val game = cartItem.game
        
        holder.binding.gameName.text = game.name
        holder.binding.gamePrice.text = String.format("%.2f€", game.price)
        holder.binding.gamePlatform.text = game.platform
        holder.binding.quantity.text = cartItem.quantity.toString()
        
        val total = game.price * cartItem.quantity
        holder.binding.itemTotal.text = String.format("%.2f€", total)
        
        holder.binding.increaseButton.setOnClickListener {
            cartItem.quantity++
            notifyItemChanged(position)
            onQuantityChanged(cartItems)
        }
        
        holder.binding.decreaseButton.setOnClickListener {
            if (cartItem.quantity > 1) {
                cartItem.quantity--
                notifyItemChanged(position)
                onQuantityChanged(cartItems)
            }
        }
        
        holder.binding.removeButton.setOnClickListener {
            // Pour simplifier, on ne gère pas la suppression ici
            // Dans une vraie app, on utiliserait un ViewModel
        }
    }
    
    override fun getItemCount(): Int = cartItems.size
}