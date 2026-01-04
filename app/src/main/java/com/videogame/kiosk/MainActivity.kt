package com.videogame.kiosk

import android.bluetooth.BluetoothAdapter
import android.bluetooth.BluetoothDevice
import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import com.videogame.kiosk.fragments.*
import com.videogame.kiosk.models.CartItem
import com.videogame.kiosk.models.Game

class MainActivity : AppCompatActivity() {
    
    private lateinit var bluetoothPrinterService: BluetoothPrinterService
    private val cartItems = mutableListOf<CartItem>()
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        
        // Initialiser le service d'impression Bluetooth
        bluetoothPrinterService = BluetoothPrinterService(this)
        
        // Charger le fragment d'accueil
        loadFragment(HomeFragment())
    }
    
    fun loadFragment(fragment: Fragment) {
        supportFragmentManager.beginTransaction()
            .replace(R.id.fragment_container, fragment)
            .addToBackStack(null)
            .commit()
    }
    
    fun navigateToCategory(category: String) {
        val fragment = CategoryFragment.newInstance(category)
        loadFragment(fragment)
    }
    
    fun navigateToGames(category: String, subcategory: String) {
        val fragment = GamesFragment.newInstance(category, subcategory)
        loadFragment(fragment)
    }
    
    fun addToCart(game: Game) {
        val existingItem = cartItems.find { it.game.id == game.id }
        if (existingItem != null) {
            existingItem.quantity++
        } else {
            cartItems.add(CartItem(game, 1))
        }
        Toast.makeText(this, "${game.name} ajouté au panier", Toast.LENGTH_SHORT).show()
    }
    
    fun navigateToCart() {
        val fragment = CartFragment.newInstance(ArrayList(cartItems))
        loadFragment(fragment)
    }
    
    fun navigateToCheckout() {
        val fragment = CheckoutFragment.newInstance(ArrayList(cartItems))
        loadFragment(fragment)
    }
    
    fun clearCart() {
        cartItems.clear()
    }
    
    fun getCartTotal(): Double {
        return cartItems.sumOf { it.game.price * it.quantity }
    }
    
    fun printReceipt(items: List<CartItem>, total: Double) {
        bluetoothPrinterService.printReceipt(items, total)
    }
    
    fun showBluetoothDevices() {
        bluetoothPrinterService.showBluetoothDevices()
    }
    
    fun connectToPrinter(device: BluetoothDevice) {
        bluetoothPrinterService.connectToDevice(device)
    }
    
    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)
        bluetoothPrinterService.onActivityResult(requestCode, resultCode, data)
    }
    
    override fun onDestroy() {
        super.onDestroy()
        bluetoothPrinterService.disconnect()
    }
}