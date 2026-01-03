package com.pmobtugasakhir.growden

import android.net.Uri
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import com.pmobtugasakhir.growden.R

class TambahProdukActivity : AppCompatActivity() {

    // Variabel global untuk menyimpan gambar sementara
    private var selectedImageUri: Uri? = null

    // Fitur untuk mengambil gambar dari Galeri HP
    private val pickImageLauncher = registerForActivityResult(ActivityResultContracts.GetContent()) { uri: Uri? ->
        if (uri != null) {
            selectedImageUri = uri
            val ivPreview = findViewById<ImageView>(R.id.ivPreviewProduk)
            ivPreview.setImageURI(uri) // Menampilkan foto yang dipilih ke layar
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_tambah_produk)

        // 1. Sambungkan Variable dengan ID yang ada di XML
        val btnKembali = findViewById<ImageButton>(R.id.btnKembali)
        val ivPreview = findViewById<ImageView>(R.id.ivPreviewProduk)
        val btnUpload = findViewById<Button>(R.id.btnUploadFoto)

        val etNama = findViewById<EditText>(R.id.etNamaProduk)
        val etKategori = findViewById<EditText>(R.id.etKategoriProduk)
        val etHarga = findViewById<EditText>(R.id.etHargaProduk)
        val etDeskripsi = findViewById<EditText>(R.id.etDeskripsiProduk)

        val btnSimpan = findViewById<Button>(R.id.btnSimpanProduk)

        // 2. Logika Tombol Kembali (Panah Kiri)
        btnKembali.setOnClickListener {
            finish() // Menutup halaman ini dan kembali ke menu sebelumnya
        }

        // 3. Logika Tombol Upload Foto
        btnUpload.setOnClickListener {
            pickImageLauncher.launch("image/*") // Membuka Galeri
        }

        // 4. Logika Tombol Simpan
        btnSimpan.setOnClickListener {
            val nama = etNama.text.toString().trim()
            val kategori = etKategori.text.toString().trim()
            val harga = etHarga.text.toString().trim()
            val deskripsi = etDeskripsi.text.toString().trim()

            // Validasi: Cek apakah semua kolom sudah diisi
            if (nama.isEmpty() || kategori.isEmpty() || harga.isEmpty() || deskripsi.isEmpty()) {
                Toast.makeText(this, "Harap isi semua data (Nama, Kategori, Harga, Deskripsi)!", Toast.LENGTH_SHORT).show()
            } else if (selectedImageUri == null) {
                // Validasi tambahan: Cek apakah foto sudah dipilih (Opsional, hapus if ini jika foto tidak wajib)
                Toast.makeText(this, "Harap pilih foto produk!", Toast.LENGTH_SHORT).show()
            } else {
                // --- DISINI LOGIKA SIMPAN KE DATABASE ---
                // Karena belum ada database, kita buat simulasi sukses saja

                Toast.makeText(this, "Berhasil menyimpan: $nama", Toast.LENGTH_LONG).show()
                finish() // Kembali ke dashboard setelah simpan
            }
        }
    }
}