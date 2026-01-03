package com.pmobtugasakhir.growden

import com.pmobtugasakhir.growden.Produk
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ImageButton
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class ProdukActivity : AppCompatActivity() {

    private var jumlahBarang = 0 // Nilai awal jumlah barang

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Ambil data produk yang dipilih dari Intent
        val produkId = intent.getIntExtra("PRODUK_ID", 1)

        // Pilih layout yang sesuai berdasarkan produk yang dipilih
        when (produkId) {
            1 -> setContentView(R.layout.activity_produk1) // Layout untuk Produk 1
            2 -> setContentView(R.layout.activity_produk2) // Layout untuk Produk 2
            3 -> setContentView(R.layout.activity_produk3) // Layout untuk Produk 3
            4 -> setContentView(R.layout.activity_produk4) // Layout untuk Produk 4
            5 -> setContentView(R.layout.activity_produk5) // Layout untuk produk 5
            6 -> setContentView(R.layout.activity_produk6) // Layout produk 6
            7 -> setContentView(R.layout.activity_produk7) // Layout produk 7
            8 -> setContentView(R.layout.activity_produk8) // Layout produk 8
            9 -> setContentView(R.layout.activity_prduk_terbaru) // Layout untuk produk terbaru
            10 -> setContentView(R.layout.activity_produk_kategori_outdor) // Layout untuk produk terbaru
            11 -> setContentView(R.layout.activity_produk_kategori_indor) // Layout untuk produk terbaru
            else -> setContentView(R.layout.activity_produk1) // Default ke Produk 1 jika tidak ada ID yang cocok
        }
        // Tambahkan logika untuk tombol Beli Sekarang
        val beliSekarangButton = findViewById<Button>(R.id.buttonBeliSekarang)
        beliSekarangButton?.setOnClickListener {
            // Pindah ke CheckoutActivity
            val intent = Intent(this, CheckoutActivity::class.java)
            startActivity(intent)
        }
        // Tambahkan logika untuk tombol kembali (back button)
        val backButton = findViewById<ImageButton>(R.id.backButton)
        backButton?.setOnClickListener {
            // Kembali ke DashboardActivity
            val intent = Intent(this, DashboardActivity::class.java)
            startActivity(intent)
            finish() // Menutup ProdukActivity agar tidak kembali ke sini
        }

        // logika untuk klik tombol tambah dan kurang barang
        val buttonMinus = findViewById<ImageButton>(R.id.buttonMinus)
        val buttonPlus = findViewById<ImageButton>(R.id.buttonPlus)
        val textJumlahBarang = findViewById<TextView>(R.id.jumlahBarang)

        // Set nilai awal jumlah barang
        textJumlahBarang?.text = jumlahBarang.toString()

        // Fungsi untuk menambah barang
        buttonPlus?.setOnClickListener {
            jumlahBarang++
            textJumlahBarang.text = jumlahBarang.toString()
        }
        // Fungsi untuk mengurangi barang
        buttonMinus?.setOnClickListener {
            if (jumlahBarang > 1) {
                jumlahBarang--
                textJumlahBarang.text = jumlahBarang.toString()
            }
        }


    }
}
