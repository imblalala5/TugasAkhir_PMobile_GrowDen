package com.pmobtugasakhir.growden

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.auth.FirebaseAuth

class LoginActivity : AppCompatActivity() {

    // Deklarasi variabel Auth untuk Firebase
    private lateinit var auth: FirebaseAuth

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        // 1. Inisialisasi Firebase (WAJIB ADA)
        auth = FirebaseAuth.getInstance()

        // 2. FITUR AUTO LOGIN
        // Cek apakah user sudah pernah login sebelumnya dan belum logout?
        // Jika ya, langsung lempar ke Dashboard tanpa perlu isi password lagi.
        if (auth.currentUser != null) {
            startActivity(Intent(this, DashboardActivity::class.java))
            finish() // Tutup LoginActivity supaya tombol back tidak balik ke sini
        }

        // 3. Hubungkan Variable dengan ID di XML (activity_login.xml)
        val emailInput = findViewById<EditText>(R.id.emailEditText)
        val passInput = findViewById<EditText>(R.id.PasseditText)
        val loginButton = findViewById<Button>(R.id.loginButton)
        val registButton = findViewById<Button>(R.id.ButtonRegis)

        // 4. Logika Tombol LOGIN (Menggunakan Server Firebase)
        loginButton.setOnClickListener {
            // Ambil teks dan hapus spasi di awal/akhir (trim)
            val email = emailInput.text.toString().trim()
            val pass = passInput.text.toString().trim()

            // Cek jika kolom kosong
            if (email.isEmpty() || pass.isEmpty()) {
                Toast.makeText(this, "Email dan Password tidak boleh kosong!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // Tampilkan pesan loading biar user tau tombol sudah ditekan
            Toast.makeText(this, "Sedang memproses login...", Toast.LENGTH_SHORT).show()

            // --- PROSES LOGIN KE GOOGLE FIREBASE ---
            auth.signInWithEmailAndPassword(email, pass)
                .addOnCompleteListener(this) { task ->
                    if (task.isSuccessful) {
                        // JIKA BERHASIL
                        Toast.makeText(this, "Login Berhasil!", Toast.LENGTH_SHORT).show()

                        // Pindah ke Dashboard
                        val intent = Intent(this, DashboardActivity::class.java)
                        startActivity(intent)
                        finish() // Tutup LoginActivity
                    } else {
                        // JIKA GAGAL
                        // Ambil pesan error asli dari server (PENTING UNTUK DIAGNOSA)
                        val errorMsg = task.exception?.message

                        // Tampilkan errornya (misal: password salah, sinyal jelek, user tidak ditemukan)
                        Toast.makeText(this, "Gagal Masuk: $errorMsg", Toast.LENGTH_LONG).show()
                    }
                }
        }

        // 5. Logika Tombol REGISTER (Pindah Halaman)
        registButton.setOnClickListener {
            val intent = Intent(this, RegisterActivity::class.java)
            startActivity(intent)
        }
    }
}