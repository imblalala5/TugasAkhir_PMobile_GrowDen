package com.pmobtugasakhir.growden

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.ImageButton
import android.widget.ImageView
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.SearchView
import androidx.cardview.widget.CardView
import com.pmobtugasakhir.growden.ProductDetailActivity
import com.pmobtugasakhir.growden.R

class IndorActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // Pastikan nama layout XML sesuai dengan file kamu
        setContentView(R.layout.activity_produk_kategori_indor)

        // =================================================================
        // 1. SETUP TOMBOL KEMBALI
        // =================================================================
        val btnKembali = findViewById<ImageButton>(R.id.btnKembali)
        btnKembali.setOnClickListener {
            finish() // Kembali ke dashboard
        }

        // =================================================================
        // 2. LOGIKA PENCARIAN (SEARCH VIEW) - Menggunakan ID CardView
        // =================================================================
        // Kita butuh ID CardView (Pembungkus) untuk disembunyikan saat mencari
        val cardSpider = findViewById<CardView>(R.id.cardSpider)
        val cardMonstera = findViewById<CardView>(R.id.cardMonstera)
        val cardKaktus = findViewById<CardView>(R.id.cardKaktus)
        val cardLidah = findViewById<CardView>(R.id.cardLidah)
        val cardAnggrek = findViewById<CardView>(R.id.cardAnggrek)
        val cardKaktusHias = findViewById<CardView>(R.id.cardKaktusHias)
        val cardMatahari = findViewById<CardView>(R.id.cardMatahari)
        val cardBonsai = findViewById<CardView>(R.id.cardBonsai)

        // Map untuk menghubungkan CardView dengan Nama Tanaman (untuk pencarian)
        val productMap = mapOf(
            cardSpider to "Spider Plant",
            cardMonstera to "Monstera",
            cardKaktus to "Kaktus Mini",
            cardLidah to "Lidah Mertua",
            cardAnggrek to "Anggrek",
            cardKaktusHias to "Kaktus Hias",
            cardMatahari to "Bunga Matahari",
            cardBonsai to "Bonsai"
        )

        val searchView = findViewById<SearchView>(R.id.searchView)

        // Agar bisa diklik di seluruh area search bar
        searchView.setOnClickListener { searchView.isIconified = false }

        searchView.setOnQueryTextListener(object : SearchView.OnQueryTextListener {
            override fun onQueryTextSubmit(query: String?): Boolean { return false }

            override fun onQueryTextChange(newText: String?): Boolean {
                val keyword = newText?.lowercase() ?: ""

                // Cek setiap kartu, apakah namanya cocok dengan ketikan user
                for ((card, name) in productMap) {
                    if (card != null) {
                        if (name.lowercase().contains(keyword)) {
                            card.visibility = View.VISIBLE
                        } else {
                            card.visibility = View.GONE
                        }
                    }
                }
                return true
            }
        })

        // =================================================================
        // 3. LOGIKA KLIK PRODUK (NAVIGASI) - Menggunakan ID ImageView
        // =================================================================
        // Ini adalah logika lama kamu agar saat gambar diklik pindah ke Detail

        findViewById<ImageView>(R.id.buttonProduk1).setOnClickListener {
            bukaDetailProduk("Spider Plant", 20000, R.drawable.produk1, "Spider plant tanaman pembersih udara.")
        }

        findViewById<ImageView>(R.id.buttonProduk2).setOnClickListener {
            bukaDetailProduk("Monstera", 50000, R.drawable.produk2, "Monstera deliciosa dengan daun unik.")
        }

        findViewById<ImageView>(R.id.buttonProduk3).setOnClickListener {
            bukaDetailProduk("Kaktus Mini", 15000, R.drawable.produk3, "Kaktus mini perawatan mudah.")
        }

        findViewById<ImageView>(R.id.buttonProduk4).setOnClickListener {
            bukaDetailProduk("Lidah Mertua", 25000, R.drawable.produk4, "Tanaman penyerap polusi udara.")
        }

        findViewById<ImageView>(R.id.buttonProduk5).setOnClickListener {
            bukaDetailProduk("Anggrek", 75000, R.drawable.produk5, "Anggrek bulan yang cantik.")
        }

        findViewById<ImageView>(R.id.buttonProduk6).setOnClickListener {
            bukaDetailProduk("Kaktus Hias", 20000, R.drawable.produk6, "Kaktus hias untuk dekorasi meja.")
        }

        findViewById<ImageView>(R.id.buttonProduk7).setOnClickListener {
            bukaDetailProduk("Bunga Matahari", 30000, R.drawable.produk7, "Bunga matahari yang cerah.")
        }

        findViewById<ImageView>(R.id.buttonProduk8).setOnClickListener {
            bukaDetailProduk("Bonsai", 150000, R.drawable.produk8, "Bonsai artistik dan eksotis.")
        }
    }

    // --- FUNGSI KHUSUS UNTUK PINDAH HALAMAN & KIRIM DATA ---
    private fun bukaDetailProduk(nama: String, harga: Int, gambarId: Int, deskripsi: String) {
        val intent = Intent(this, ProductDetailActivity::class.java)
        intent.putExtra("NAMA_PRODUK", nama)
        intent.putExtra("HARGA_SATUAN", harga)
        intent.putExtra("GAMBAR_ID", gambarId)
        intent.putExtra("DESKRIPSI", deskripsi)
        startActivity(intent)
    }
}