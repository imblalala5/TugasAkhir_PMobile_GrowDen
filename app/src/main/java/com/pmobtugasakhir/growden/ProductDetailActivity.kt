package com.pmobtugasakhir.growden

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import java.text.NumberFormat
import java.util.Locale

class ProductDetailActivity : AppCompatActivity() {

    // --- VARIABEL GLOBAL ---
    private var quantity = 1
    private var basePrice = 0 // Harga dasar (akan diisi dari Dashboard)

    // Komponen Tampilan (View)
    private lateinit var tvQuantity: TextView
    private lateinit var tvSubtotal: TextView
    private lateinit var imgProduct: ImageView
    private lateinit var tvTitle: TextView
    private lateinit var tvDesc: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_product_detail)

        // --- 1. HUBUNGKAN ID XML ---
        // Pastikan ID ini SAMA PERSIS dengan yang ada di activity_product_detail.xml kamu
        val btnBack = findViewById<ImageView>(R.id.backButton)
        val btnPlus = findViewById<ImageView>(R.id.btnPlus)
        val btnMinus = findViewById<ImageView>(R.id.btnMinus)
        val btnBuy = findViewById<Button>(R.id.buyButton)

        tvQuantity = findViewById(R.id.tvQuantity)
        tvSubtotal = findViewById(R.id.tvSubtotal)
        imgProduct = findViewById(R.id.imgProduk)       // ID untuk Gambar Besar
        tvTitle = findViewById(R.id.tvNamaProduk)       // ID untuk Judul Produk

        // Coba cari ID deskripsi (jika di XML kamu ada TextView untuk deskripsi)
        // Kalau di XML kamu ID-nya beda (misal 'descText'), ganti yang di dalam kurung.
        // Jika error, pastikan ID 'descText' atau 'tvDeskripsi' ada di XML.
        try {
            tvDesc = findViewById(R.id.descText)
        } catch (e: Exception) {
            // Jika tidak ketemu, biarkan saja agar tidak force close
        }

        // --- 2. TERIMA DATA DARI DASHBOARD ---
        // "Kunci" di sini (warna hijau) harus sama dengan yang ditulis di DashboardActivity
        val namaProduk = intent.getStringExtra("NAMA_PRODUK") ?: "Nama Produk"
        basePrice = intent.getIntExtra("HARGA_SATUAN", 0)
        val gambarId = intent.getIntExtra("GAMBAR_ID", R.drawable.ic_launcher_background)
        val deskripsi = intent.getStringExtra("DESKRIPSI") ?: "Deskripsi tidak tersedia."

        // --- 3. TAMPILKAN DATA KE LAYAR ---
        tvTitle.text = namaProduk
        imgProduct.setImageResource(gambarId) // Ini akan memunculkan gambar produk1/produk2 dst

        // Tampilkan deskripsi jika View-nya ketemu
        if (::tvDesc.isInitialized) {
            tvDesc.text = deskripsi
        }

        // Panggil fungsi update harga agar tampilan awal benar (misal Rp 20.000)
        updatePriceDisplay()

        // --- 4. LOGIKA TOMBOL ---

        // Tombol Plus (+)
        btnPlus.setOnClickListener {
            quantity++ // Tambah jumlah
            updatePriceDisplay() // Update harga total
        }

        // Tombol Minus (-)
        btnMinus.setOnClickListener {
            if (quantity > 1) {
                quantity-- // Kurang jumlah
                updatePriceDisplay() // Update harga total
            } else {
                Toast.makeText(this, "Minimal pembelian 1 item", Toast.LENGTH_SHORT).show()
            }
        }

        // Tombol Kembali
        btnBack.setOnClickListener { finish() }

        // Tombol Beli Sekarang
        // Tombol Beli Sekarang
        btnBuy.setOnClickListener {
            // 1. Hitung Total Akhir
            val totalBayar = basePrice * quantity

            // 2. Siapkan Niat (Intent) ke Halaman Checkout
            val intentCheckout = Intent(this, CheckoutActivity::class.java)

            // 3. Masukkan Data ke Amplop
            intentCheckout.putExtra("NAMA_PRODUK", namaProduk)
            intentCheckout.putExtra("TOTAL_HARGA", totalBayar) // Kirim Harga Total
            intentCheckout.putExtra("JUMLAH_ITEM", quantity)   // Kirim Jumlah
            intentCheckout.putExtra("GAMBAR_ID", gambarId)     // Kirim Gambar

            // 4. Berangkat!
            startActivity(intentCheckout)
        }
    }

    // --- 5. FUNGSI UPDATE HARGA & FORMAT RUPIAH ---
    private fun updatePriceDisplay() {
        // Update angka jumlah di tengah
        tvQuantity.text = quantity.toString()

        // Hitung total (Harga Dasar x Jumlah)
        val totalHarga = basePrice * quantity

        // Tampilkan ke layar dengan format Rupiah
        tvSubtotal.text = formatRupiah(totalHarga)
    }

    // Helper untuk membuat format Rp (biar rapi)
    private fun formatRupiah(number: Int): String {
        val localeID = Locale("in", "ID")
        val numberFormat = NumberFormat.getCurrencyInstance(localeID)
        // Format aslinya "Rp20.000,00". Kita rapikan jadi "Rp 20.000"
        return numberFormat.format(number).replace("Rp", "Rp ").replace(",00", "")
    }
}