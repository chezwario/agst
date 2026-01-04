package com.videogame.kiosk

import android.app.Activity
import android.bluetooth.BluetoothAdapter
import android.bluetooth.BluetoothDevice
import android.bluetooth.BluetoothSocket
import android.content.Intent
import android.widget.Toast
import com.videogame.kiosk.models.CartItem
import java.io.IOException
import java.io.OutputStream
import java.util.*

class BluetoothPrinterService(private val activity: Activity) {
    
    private val bluetoothAdapter: BluetoothAdapter? = BluetoothAdapter.getDefaultAdapter()
    private var bluetoothSocket: BluetoothSocket? = null
    private var outputStream: OutputStream? = null
    
    companion object {
        private const val REQUEST_ENABLE_BT = 1
        private val UUID_PRINTER = UUID.fromString("00001101-0000-1000-8000-00805F9B34FB")
    }
    
    fun showBluetoothDevices() {
        if (bluetoothAdapter == null) {
            Toast.makeText(activity, "Bluetooth non supporté", Toast.LENGTH_SHORT).show()
            return
        }
        
        if (!bluetoothAdapter.isEnabled) {
            val enableBtIntent = Intent(BluetoothAdapter.ACTION_REQUEST_ENABLE)
            activity.startActivityForResult(enableBtIntent, REQUEST_ENABLE_BT)
        } else {
            // Afficher la liste des appareils appairés
            val pairedDevices: Set<BluetoothDevice> = bluetoothAdapter.bondedDevices
            val devices = pairedDevices.filter { it.name?.contains("printer", true) == true ||
                                               it.name?.contains("pos", true) == true }
            
            if (devices.isNotEmpty()) {
                // Ici, vous pouvez afficher un dialogue pour sélectionner l'imprimante
                // Pour simplifier, on prend la première imprimante trouvée
                connectToDevice(devices.first())
            } else {
                Toast.makeText(activity, "Aucune imprimante Bluetooth trouvée", Toast.LENGTH_SHORT).show()
            }
        }
    }
    
    fun connectToDevice(device: BluetoothDevice) {
        try {
            bluetoothSocket = device.createRfcommSocketToServiceRecord(UUID_PRINTER)
            bluetoothSocket?.connect()
            outputStream = bluetoothSocket?.outputStream
            Toast.makeText(activity, "Connecté à ${device.name}", Toast.LENGTH_SHORT).show()
        } catch (e: IOException) {
            Toast.makeText(activity, "Échec de connexion", Toast.LENGTH_SHORT).show()
            e.printStackTrace()
        }
    }
    
    fun printReceipt(items: List<CartItem>, total: Double) {
        if (outputStream == null) {
            Toast.makeText(activity, "Veuillez connecter une imprimante", Toast.LENGTH_SHORT).show()
            return
        }
        
        try {
            val receipt = buildReceipt(items, total)
            outputStream?.write(receipt.toByteArray(Charsets.UTF_8))
            outputStream?.flush()
            Toast.makeText(activity, "Ticket imprimé", Toast.LENGTH_SHORT).show()
        } catch (e: IOException) {
            Toast.makeText(activity, "Erreur d'impression", Toast.LENGTH_SHORT).show()
            e.printStackTrace()
        }
    }
    
    private fun buildReceipt(items: List<CartItem>, total: Double): String {
        val sb = StringBuilder()
        
        // En-tête
        sb.append("\n")
        sb.append("=".repeat(32)).append("\n")
        sb.append("BOUTIQUE DE JEUX VIDEO\n")
        sb.append("=".repeat(32)).append("\n")
        sb.append("Date: ${java.text.SimpleDateFormat("dd/MM/yyyy HH:mm").format(Date())}\n")
        sb.append("-".repeat(32)).append("\n")
        
        // Articles
        sb.append("QUANTITE  JEU                    PRIX\n")
        sb.append("-".repeat(32)).append("\n")
        
        items.forEach { item ->
            val name = if (item.game.name.length > 20) item.game.name.substring(0, 17) + "..." else item.game.name
            sb.append("${item.quantity.toString().padEnd(9)} ${name.padEnd(20)} ${String.format("%.2f€", item.game.price)}\n")
        }
        
        // Total
        sb.append("-".repeat(32)).append("\n")
        sb.append("TOTAL: ${String.format("%.2f", total)}€\n".padStart(32))
        sb.append("=".repeat(32)).append("\n")
        sb.append("MERCI DE VOTRE ACHAT!\n")
        sb.append("\n\n\n\n\n") // Espace pour couper
        
        return sb.toString()
    }
    
    fun disconnect() {
        try {
            outputStream?.close()
            bluetoothSocket?.close()
        } catch (e: IOException) {
            e.printStackTrace()
        }
    }
    
    fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        if (requestCode == REQUEST_ENABLE_BT) {
            if (resultCode == Activity.RESULT_OK) {
                showBluetoothDevices()
            } else {
                Toast.makeText(activity, "Bluetooth requis pour l'impression", Toast.LENGTH_SHORT).show()
            }
        }
    }
}