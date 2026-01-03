package com.pmobtugasakhir.growden

import android.content.Intent
import android.os.Bundle
import android.widget.ImageButton
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.cardview.widget.CardView
import com.google.firebase.auth.FirebaseAuth // Import Wajib Firebase

class ProfileActivity : AppCompatActivity() {

    // Deklarasi variabel
    private lateinit var auth: FirebaseAuth
    private lateinit var tvNama: TextView
    private lateinit var tvEmail: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_profil)

        // 1. Inisialisasi Firebase
        auth = FirebaseAuth.getInstance()

        // 2. Hubungkan ID Komponen dari XML (ID Tetap Sama)
        val backButton = findViewById<ImageButton>(R.id.backButton)
        tvNama = findViewById(R.id.tvNamaUser)
        tvEmail = findViewById(R.id.tvEmailUser)
        val cardEdit = findViewById<CardView>(R.id.cardEditProfile)
        val cardLogout = findViewById<CardView>(R.id.cardLogout)

        // 3. Logika Tombol Kembali
        backButton.setOnClickListener {
            finish() // Kembali ke Dashboard
        }

        // 4. Logika Tombol Edit Information
        cardEdit.setOnClickListener {
            val intent = Intent(this, EditProfileActivity::class.java)
            startActivity(intent)
        }

        // 5. Logika Fitur Logout (VERSI FIREBASE)
        cardLogout.setOnClickListener {
            // PENTING: Perintah logout dari server Google
            auth.signOut()

            Toast.makeText(this, "Berhasil Logout", Toast.LENGTH_SHORT).show()

            // Arahkan ke LoginActivity
            val intent = Intent(this, LoginActivity::class.java)

            // FLAG ini WAJIB supaya user nggak bisa pencet tombol BACK buat masuk lagi
            intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK

            startActivity(intent)
            finish()
        }
    }

    // Dipanggil setiap kali halaman ini muncul (biar update kalau habis edit profil)
    override fun onResume() {
        super.onResume()
        ambilDataUser()
    }

    private fun ambilDataUser() {
        // Ambil User yang sedang Login sekarang
        val user = auth.currentUser

        if (user != null) {
            // Tampilkan Email dari Firebase
            tvEmail.text = user.email

            // Tampilkan Nama (DisplayName) dari Firebase
            // Kalau nama belum di-set, pakai default "User GrowDen"
            val nama = user.displayName
            if (nama.isNullOrEmpty()) {
                tvNama.text = "User GrowDen"
            } else {
                tvNama.text = nama
            }
        }
    }
}