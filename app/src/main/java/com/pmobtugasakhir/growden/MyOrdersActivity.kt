package com.pmobtugasakhir.growden

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import java.text.NumberFormat
import java.util.*

class MyOrdersActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_my_orders)

        val ivProduk = findViewById<ImageView>(R.id.ivOrderProduk)
        val tvNama = findViewById<TextView>(R.id.tvOrderNama)
        val tvHarga = findViewById<TextView>(R.id.tvOrderHarga)
        val btnHome = findViewById<Button>(R.id.btnBackHome)

        // Terima data
        val nama = intent.getStringExtra("NAMA_PRODUK")
        val harga = intent.getIntExtra("TOTAL_HARGA", 0)
        val gambar = intent.getIntExtra("GAMBAR_ID", R.drawable.produk1)

        // Set ke view
        tvNama.text = nama
        ivProduk.setImageResource(gambar)

        val formatRupiah = NumberFormat.getCurrencyInstance(Locale("in", "ID"))
        tvHarga.text = formatRupiah.format(harga).replace(",00", "")

        btnHome.setOnClickListener {
            startActivity(Intent(this, DashboardActivity::class.java))
            finish()
        }
    }
}