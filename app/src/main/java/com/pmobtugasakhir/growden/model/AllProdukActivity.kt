package com.pmobtugasakhir.growden

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.ImageButton
import android.widget.ImageView
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.SearchView
import androidx.cardview.widget.CardView

class AllProdukActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_all_produk)

        // 1. TOMBOL KEMBALI
        findViewById<ImageButton>(R.id.btnKembali).setOnClickListener {
            finish()
        }

        // 2. MAPPING DATA UNTUK FITUR SEARCH (Menghubungkan Card dengan Nama Produk)
        val productMap = mapOf(
            findViewById<CardView>(R.id.cardSpider) to "Spider Plant",
            findViewById<CardView>(R.id.cardMonstera) to "Monstera",
            findViewById<CardView>(R.id.cardKaktus) to "Kaktus Mini",
            findViewById<CardView>(R.id.cardLidah) to "Lidah Mertua",
            findViewById<CardView>(R.id.cardBougenville) to "Bougenville",
            findViewById<CardView>(R.id.cardPucuk) to "Pucuk Merah",
            findViewById<CardView>(R.id.cardKamboja) to "Kamboja",
            findViewById<CardView>(R.id.cardCemara) to "Cemara",
            findViewById<CardView>(R.id.cardSekop) to "Sekop Taman",
            findViewById<CardView>(R.id.cardPupuk) to "Pupuk NPK",
            findViewById<CardView>(R.id.cardPot) to "Pot Keramik",
            findViewById<CardView>(R.id.cardSiram) to "Penyiram Air"
        )

        val searchView = findViewById<SearchView>(R.id.searchView)
        searchView.setOnClickListener { searchView.isIconified = false }

        // 3. LOGIKA MENANGKAP DATA SEARCH DARI DASHBOARD
        val kataKunciDariHome = intent.getStringExtra("KATA_KUNCI")
        if (kataKunciDariHome != null) {
            searchView.setQuery(kataKunciDariHome, false)
            searchView.isIconified = false
            searchView.clearFocus()
            filterList(kataKunciDariHome, productMap)
        }

        // 4. LOGIKA PENCARIAN MANUAL
        searchView.setOnQueryTextListener(object : SearchView.OnQueryTextListener {
            override fun onQueryTextSubmit(query: String?): Boolean { return false }
            override fun onQueryTextChange(newText: String?): Boolean {
                filterList(newText, productMap)
                return true
            }
        })

        // 5. LOGIKA KLIK DETAIL PRODUK (Gambar Baru Sudah Dimasukkan di Sini)
        // Format: setupKlik(ID_IMAGE_DI_XML, Nama, Harga, ID_DRAWABLE, Deskripsi)

        // --- Koleksi Indoor ---
        setupKlik(R.id.imgSpider, "Spider Plant", 20000, R.drawable.produk1, "Tanaman indoor pembersih udara yang efektif.")
        setupKlik(R.id.imgMonstera, "Monstera", 50000, R.drawable.produk2, "Tanaman estetik dengan daun berlubang yang unik.")
        setupKlik(R.id.imgKaktus, "Kaktus Mini", 15000, R.drawable.produk3, "Kaktus mungil yang cocok untuk hiasan meja kerja.")
        setupKlik(R.id.imgLidah, "Lidah Mertua", 25000, R.drawable.produk4, "Menghasilkan oksigen melimpah di malam hari.")

        // --- Koleksi Outdoor ---
        setupKlik(R.id.imgBougenville, "Bougenville", 35000, R.drawable.produk1, "Bunga kertas yang tahan panas matahari.")
        setupKlik(R.id.imgPucuk, "Pucuk Merah", 25000, R.drawable.produk1, "Tanaman hias yang sering digunakan sebagai pagar.")
        setupKlik(R.id.imgKamboja, "Kamboja", 60000, R.drawable.produk1, "Bunga kamboja cantik untuk halaman depan.")
        setupKlik(R.id.imgCemara, "Cemara", 85000, R.drawable.produk1, "Pohon cemara kecil untuk nuansa pegunungan.")

        // --- Tools & Pupuk (GAMBAR SUDAH DISESUAIKAN) ---
        setupKlik(R.id.imgSekop, "Sekop Taman", 55000, R.drawable.sekop, "Sekop stainless steel berkualitas tinggi.")
        setupKlik(R.id.imgPupuk, "Pupuk NPK", 20000, R.drawable.pupuk, "Pupuk pertumbuhan untuk nutrisi tanaman maksimal.")
        setupKlik(R.id.imgPot, "Pot Keramik", 45000, R.drawable.pot, "Pot bahan keramik mewah untuk interior rumah.")
        setupKlik(R.id.imgSiram, "Penyiram Air", 30000, R.drawable.penyiram, "Alat siram praktis dengan aliran air lembut.")
    }

    private fun filterList(text: String?, map: Map<CardView?, String>) {
        val keyword = text?.lowercase() ?: ""
        for ((card, name) in map) {
            if (card != null) {
                card.visibility = if (name.lowercase().contains(keyword)) View.VISIBLE else View.GONE
            }
        }
    }

    private fun setupKlik(imgId: Int, nama: String, harga: Int, gambar: Int, deskripsi: String) {
        findViewById<ImageView>(imgId)?.setOnClickListener {
            val intent = Intent(this, ProductDetailActivity::class.java)
            intent.putExtra("NAMA_PRODUK", nama)
            intent.putExtra("HARGA_SATUAN", harga)
            intent.putExtra("GAMBAR_ID", gambar)
            intent.putExtra("DESKRIPSI", deskripsi)
            startActivity(intent)
        }
    }
}