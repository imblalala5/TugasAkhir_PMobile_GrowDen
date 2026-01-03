package com.pmobtugasakhir.growden

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.ImageButton
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.UserProfileChangeRequest

class EditProfileActivity : AppCompatActivity() {

    private lateinit var auth: FirebaseAuth

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_edit_profile)

        // 1. Inisialisasi Firebase
        auth = FirebaseAuth.getInstance()
        val user = auth.currentUser

        // 2. Hubungkan dengan ID XML (Sesuai punya kamu)
        val etNama = findViewById<EditText>(R.id.etEditNama)
        val etEmail = findViewById<EditText>(R.id.etEditEmail)
        val etPass = findViewById<EditText>(R.id.etEditPassword)
        val btnSimpan = findViewById<Button>(R.id.btnSimpanPerubahan)
        val btnBack = findViewById<ImageButton>(R.id.backButton)

        // 3. Tampilkan data user SAAT INI dari Firebase
        if (user != null) {
            // Tampilkan nama (jika ada)
            etNama.setText(user.displayName)
            // Tampilkan email
            etEmail.setText(user.email)
            // Password sengaja dikosongkan karena Firebase melarang kita intip password user
            // User hanya isi kolom ini kalau mau GANTI password
        }

        // 4. Tombol Kembali
        btnBack.setOnClickListener { finish() }

        // 5. Simpan Perubahan ke Firebase
        btnSimpan.setOnClickListener {
            val namaBaru = etNama.text.toString().trim()
            val emailBaru = etEmail.text.toString().trim()
            val passBaru = etPass.text.toString().trim()

            if (user != null) {
                // A. UPDATE NAMA (DisplayName)
                if (namaBaru.isNotEmpty()) {
                    val profileUpdates = UserProfileChangeRequest.Builder()
                        .setDisplayName(namaBaru)
                        .build()
                    user.updateProfile(profileUpdates)
                }

                // B. UPDATE EMAIL (Jika berubah)
                if (emailBaru.isNotEmpty() && emailBaru != user.email) {
                    user.updateEmail(emailBaru).addOnFailureListener {
                        Toast.makeText(this, "Gagal ganti email: ${it.message}", Toast.LENGTH_SHORT).show()
                    }
                }

                // C. UPDATE PASSWORD (Hanya jika diisi)
                if (passBaru.isNotEmpty()) {
                    if (passBaru.length >= 6) {
                        user.updatePassword(passBaru).addOnFailureListener {
                            Toast.makeText(this, "Gagal ganti password: ${it.message}", Toast.LENGTH_SHORT).show()
                        }
                    } else {
                        Toast.makeText(this, "Password baru minimal 6 karakter!", Toast.LENGTH_SHORT).show()
                        return@setOnClickListener // Berhenti di sini kalau password kependekan
                    }
                }

                // Jika semua lancar
                Toast.makeText(this, "Profil sedang diperbarui...", Toast.LENGTH_SHORT).show()

                // Tutup activity
                finish()

                // Jalankan animasi yang kamu minta
                overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out)
            } else {
                Toast.makeText(this, "User tidak ditemukan, silakan login ulang.", Toast.LENGTH_SHORT).show()
            }
        }
    }
}