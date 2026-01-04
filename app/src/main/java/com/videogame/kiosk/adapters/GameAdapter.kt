package com.videogame.kiosk

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.videogame.kiosk.databinding.ItemGameBinding
import com.videogame.kiosk.models.Game

class GameAdapter(
    private val games: List<Game>,
    private val onAddToCart: (Game) -> Unit
) : RecyclerView.Adapter<GameAdapter.GameViewHolder>() {
    
    inner class GameViewHolder(val binding: ItemGameBinding) : RecyclerView.ViewHolder(binding.root)
    
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): GameViewHolder {
        val binding = ItemGameBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return GameViewHolder(binding)
    }
    
    override fun onBindViewHolder(holder: GameViewHolder, position: Int) {
        val game = games[position]
        
        holder.binding.gameName.text = game.name
        holder.binding.gamePrice.text = String.format("%.2f€", game.price)
        holder.binding.gamePlatform.text = game.platform
        
        // Image par défaut basée sur la plateforme
        val platformIcon = when {
            game.platform.contains("PS") -> R.drawable.ic_playstation
            game.platform.contains("XBOX") -> R.drawable.ic_xbox
            else -> R.drawable.ic_nintendo
        }
        holder.binding.platformIcon.setImageResource(platformIcon)
        
        holder.binding.addToCartButton.setOnClickListener {
            onAddToCart(game)
        }
    }
    
    override fun getItemCount(): Int = games.size
}