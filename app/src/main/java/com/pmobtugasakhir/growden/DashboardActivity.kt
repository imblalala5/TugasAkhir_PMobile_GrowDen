package com.pmobtugasakhir.growden

import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.ImageView
import android.widget.ScrollView
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.SearchView
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.bottomnavigation.BottomNavigationView
import com.pmobtugasakhir.growden.AllProdukActivity
import com.pmobtugasakhir.growden.IndorActivity
import com.pmobtugasakhir.growden.OutdorActivity
import com.pmobtugasakhir.growden.TambahProdukActivity

@Suppress("DEPRECATION")
class DashboardActivity : AppCompatActivity() {

    private lateinit var searchAdapter: SearchAdapter
    private lateinit var allProductList: List<ProdukModel>

    @SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_dashboard)

        // 1. DATA MASTER PRODUK (DESKRIPSI SUDAH DI-UPDATE MENJADI LEBIH MENARIK)
        allProductList = listOf(
            ProdukModel(
                "Spider Plant",
                20000,
                R.drawable.produk1,
                "Tanaman gantung yang cantik dan super tangguh! Sangat efektif membersihkan udara di dalam ruangan dan aman untuk hewan peliharaan."
            ),
            ProdukModel(
                "Monstera",
                50000,
                R.drawable.produk2,
                "Tanaman hits idola para selebgram! Daunnya yang lebar dengan lubang alami bikin ruangan kamu langsung terlihat estetik dan tropis."
            ),
            ProdukModel(
                "Kaktus Mini",
                15000,
                R.drawable.produk6,
                "Si kecil yang imut dan tangguh. Cocok banget ditaruh di meja belajar atau kerja biar nggak stres. Hemat air, cukup disiram seminggu sekali."
            ),
            ProdukModel(
                "Lidah Mertua",
                25000,
                R.drawable.produk1,
                "Penyaring udara alami terbaik di dunia. Jago banget menyerap racun (polusi) dan menghasilkan oksigen di malam hari. Wajib punya di kamar tidur!"
            ),
            ProdukModel(
                "Anggrek Bulan",
                75000,
                R.drawable.bunga2,
                "Simbol keanggunan dan kemewahan. Bunganya awet berbulan-bulan dan warnanya bikin hati tenang. Cocok dijadikan hadiah spesial."
            ),
            ProdukModel(
                "Bunga Matahari",
                30000,
                R.drawable.produk7,
                "Hadirkan keceriaan di tamanmu! Bunganya yang kuning cerah selalu mengikuti arah matahari, memberikan energi positif setiap pagi."
            ),
            ProdukModel(
                "Bonsai Beringin",
                150000,
                R.drawable.produk8,
                "Karya seni hidup yang eksotis. Memiliki bentuk batang yang artistik dan daun rimbun, menciptakan suasana zen yang menenangkan di rumah."
            )
        )

        // 2. INISIALISASI VIEW
        val searchView = findViewById<SearchView>(R.id.searchView)
        val rvSearchResults = findViewById<RecyclerView>(R.id.rvSearchResults)
        val layoutDashboardContent = findViewById<ScrollView>(R.id.layoutDashboardContent)

        // Setup Search
        searchAdapter = SearchAdapter(allProductList) { produk ->
            bukaDetailProduk(produk)
        }
        rvSearchResults.layoutManager = LinearLayoutManager(this)
        rvSearchResults.adapter = searchAdapter

        // 3. LOGIKA SEARCH
        searchView.setOnQueryTextListener(object : SearchView.OnQueryTextListener {
            override fun onQueryTextSubmit(query: String?): Boolean {
                searchView.clearFocus()
                return true
            }

            override fun onQueryTextChange(newText: String?): Boolean {
                val keyword = newText?.lowercase() ?: ""
                if (keyword.isNotEmpty()) {
                    layoutDashboardContent.visibility = View.GONE
                    rvSearchResults.visibility = View.VISIBLE
                    val filteredList = allProductList.filter { it.nama.lowercase().contains(keyword) }
                    searchAdapter.updateList(filteredList)
                } else {
                    layoutDashboardContent.visibility = View.VISIBLE
                    rvSearchResults.visibility = View.GONE
                }
                return true
            }
        })

        searchView.setOnCloseListener {
            layoutDashboardContent.visibility = View.VISIBLE
            rvSearchResults.visibility = View.GONE
            false
        }

        // 4. BOTTOM NAVIGATION
        val bottomNav = findViewById<BottomNavigationView>(R.id.bottomNavigation)
        bottomNav.selectedItemId = R.id.nav_home
        bottomNav.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_home -> true
                R.id.nav_chat -> { startActivity(Intent(this, ChatActivity::class.java)); true }
                R.id.nav_notifications -> { startActivity(Intent(this, NotificationActivity::class.java)); true }
                R.id.nav_profile -> { startActivity(Intent(this, ProfileActivity::class.java)); true }
                else -> false
            }
        }

        setupDashboardButtons()
    }

    private fun setupDashboardButtons() {
        // --- Menu Kategori ---
        findViewById<ImageView>(R.id.ButtonKategoriOutdor).setOnClickListener { startActivity(Intent(this, OutdorActivity::class.java)) }
        findViewById<ImageView>(R.id.ButtonKategoriIntdor).setOnClickListener { startActivity(Intent(this, IndorActivity::class.java)) }
        findViewById<ImageView>(R.id.ButtonKategoriNew).setOnClickListener { startActivity(Intent(this, TambahProdukActivity::class.java)) }
        findViewById<ImageView>(R.id.ButtonKategoriAll).setOnClickListener { startActivity(Intent(this, AllProdukActivity::class.java)) }
        findViewById<Button>(R.id.buttonLihatSemua).setOnClickListener { startActivity(Intent(this, AllProdukActivity::class.java)) }

        // --- TOMBOL PROMO ---
        findViewById<Button>(R.id.buttonAmbilPromo).setOnClickListener {
            val produkPromo = allProductList[0] // Mengambil Spider Plant
            bukaDetailProduk(produkPromo)
        }

        // --- Setup Klik Gambar Produk (Buka Detail) ---
        findViewById<ImageView>(R.id.buttonProduk1).setOnClickListener { bukaDetailProduk(allProductList[0]) }
        findViewById<ImageView>(R.id.buttonProduk1_1).setOnClickListener { bukaDetailProduk(allProductList[0]) }
        findViewById<ImageView>(R.id.buttonProduk2).setOnClickListener { bukaDetailProduk(allProductList[1]) }
        findViewById<ImageView>(R.id.buttonProduk3).setOnClickListener { bukaDetailProduk(allProductList[2]) }
        findViewById<ImageView>(R.id.buttonProduk4).setOnClickListener { bukaDetailProduk(allProductList[3]) }
        findViewById<ImageView>(R.id.buttonProduk5).setOnClickListener { bukaDetailProduk(allProductList[4]) }
        findViewById<ImageView>(R.id.buttonProduk7).setOnClickListener { bukaDetailProduk(allProductList[5]) }
        findViewById<ImageView>(R.id.buttonProduk8).setOnClickListener { bukaDetailProduk(allProductList[6]) }
    }

    // FUNGSI BUKA DETAIL
    private fun bukaDetailProduk(produk: ProdukModel) {
        val intent = Intent(this, ProductDetailActivity::class.java)
        intent.putExtra("NAMA_PRODUK", produk.nama)
        intent.putExtra("HARGA_SATUAN", produk.harga)
        intent.putExtra("GAMBAR_ID", produk.gambar)
        intent.putExtra("DESKRIPSI", produk.deskripsi)
        startActivity(intent)
    }
}