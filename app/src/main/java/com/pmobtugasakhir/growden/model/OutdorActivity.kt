package com.pmobtugasakhir.growden

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.ImageButton
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.SearchView // Import untuk Search
import androidx.cardview.widget.CardView
import com.pmobtugasakhir.growden.ProductDetailActivity
import com.pmobtugasakhir.growden.R

class OutdorActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_produk_kategori_outdor)

        // 1. TOMBOL KEMBALI
        val btnKembali = findViewById<ImageButton>(R.id.btnKembali)
        btnKembali.setOnClickListener {
            finish()
        }

        // 2. INISIALISASI CARDVIEW (KOTAK HIJAU)
        val card1 = findViewById<CardView>(R.id.cardOutdor1)
        val card2 = findViewById<CardView>(R.id.cardOutdor2)
        val card3 = findViewById<CardView>(R.id.cardOutdor3)
        val card4 = findViewById<CardView>(R.id.cardOutdor4)
        val card5 = findViewById<CardView>(R.id.cardOutdor5)
        val card6 = findViewById<CardView>(R.id.cardOutdor6)
        val card7 = findViewById<CardView>(R.id.cardOutdor7)
        val card8 = findViewById<CardView>(R.id.cardOutdor8)

        // 3. SET AKSI KLIK PADA KOTAK HIJAU (KE HALAMAN DETAIL)
        card1.setOnClickListener {
            bukaDetailProduk("Bougenville", 35000, R.drawable.produk1, "Bougenville tanaman tahan panas dengan bunga warna-warni.")
        }
        card2.setOnClickListener {
            bukaDetailProduk("Pucuk Merah", 25000, R.drawable.produk1, "Tanaman hias dengan pucuk daun berwarna merah indah.")
        }
        card3.setOnClickListener {
            bukaDetailProduk("Kamboja", 60000, R.drawable.produk1, "Kamboja Jepang berbatang unik dan bunga cantik.")
        }
        card4.setOnClickListener {
            bukaDetailProduk("Cemara", 85000, R.drawable.produk1, "Cemara udang yang artistik, cocok untuk taman.")
        }
        card5.setOnClickListener {
            bukaDetailProduk("Melati", 10000, R.drawable.produk1, "Melati putih dengan wangi yang semerbak.")
        }
        card6.setOnClickListener {
            bukaDetailProduk("Palem", 90000, R.drawable.produk1, "Palem hias untuk memberikan nuansa tropis.")
        }
        card7.setOnClickListener {
            bukaDetailProduk("Tabebuya", 120000, R.drawable.produk1, "Pohon Tabebuya berbunga mirip Sakura.")
        }
        card8.setOnClickListener {
            bukaDetailProduk("Asoka", 15000, R.drawable.produk1, "Bunga Asoka yang rimbun dan mudah dirawat.")
        }

        // --- [BARU] 4. FITUR PENCARIAN (SEARCH VIEW) ---
        val searchView = findViewById<SearchView>(R.id.searchView)

        // Listener saat user mengetik
        searchView.setOnQueryTextListener(object : SearchView.OnQueryTextListener {
            override fun onQueryTextSubmit(query: String?): Boolean {
                return false
            }

            override fun onQueryTextChange(newText: String?): Boolean {
                // Panggil fungsi filter di bawah setiap kali ngetik
                filterList(newText)
                return true
            }
        })
    }

    // --- FUNGSI 1: PINDAH KE DETAIL ---
    private fun bukaDetailProduk(nama: String, harga: Int, gambarId: Int, deskripsi: String) {
        val intent = Intent(this, ProductDetailActivity::class.java)
        intent.putExtra("NAMA_PRODUK", nama)
        intent.putExtra("HARGA_SATUAN", harga)
        intent.putExtra("GAMBAR_ID", gambarId)
        intent.putExtra("DESKRIPSI", deskripsi)
        startActivity(intent)
    }

    // --- [BARU] FUNGSI 2: LOGIKA FILTER PENCARIAN ---
    private fun filterList(text: String?) {
        val keyword = text?.lowercase() ?: ""

        // Daftar Map: ID CardView -> Nama Tanaman (harus huruf kecil semua)
        val mapProduk = mapOf(
            R.id.cardOutdor1 to "bougenville",
            R.id.cardOutdor2 to "pucuk merah",
            R.id.cardOutdor3 to "kamboja",
            R.id.cardOutdor4 to "cemara",
            R.id.cardOutdor5 to "melati",
            R.id.cardOutdor6 to "palem",
            R.id.cardOutdor7 to "tabebuya",
            R.id.cardOutdor8 to "asoka"
        )

        // Cek satu-satu
        for ((idCard, namaTanaman) in mapProduk) {
            val card = findViewById<CardView>(idCard)
            if (card != null) {
                if (namaTanaman.contains(keyword)) {
                    card.visibility = View.VISIBLE // Tampilkan
                } else {
                    card.visibility = View.GONE    // Sembunyikan
                }
            }
        }
    }
}