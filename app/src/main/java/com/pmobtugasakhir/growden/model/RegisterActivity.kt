package com.pmobtugasakhir.growden

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.auth.FirebaseAuth // Import Wajib buat Firebase

class RegisterActivity : AppCompatActivity() {

    // Deklarasi variabel Firebase
    private lateinit var auth: FirebaseAuth

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_register)

        // 1. Aktifkan Firebase
        auth = FirebaseAuth.getInstance()

        // ID TETAP SAMA (Jangan Diubah)
        val emailEdit = findViewById<EditText>(R.id.emailEdit)
        val passEdit = findViewById<EditText>(R.id.PassEdit)
        val registButton = findViewById<Button>(R.id.RegistButton)

        registButton.setOnClickListener {
            val email = emailEdit.text.toString().trim()
            val password = passEdit.text.toString().trim()

            // --- TAMBAHAN KODE DETEKTIF (HAPUS NANTI KALAU SUDAH BERES) ---
            // Ini biar kamu lihat persis apa yang diketik sistem
            Toast.makeText(this, "Mendaftarkan Password: [$password]", Toast.LENGTH_LONG).show()
            // -------------------------------------------------------------

            if (email.isEmpty() || password.isEmpty()) {
                Toast.makeText(this, "Isi email dan password dulu ya!", Toast.LENGTH_SHORT).show()
            } else if (password.length < 6) {
                Toast.makeText(this, "Password minimal 6 karakter!", Toast.LENGTH_SHORT).show()
            } else {
                // LANJUT KE FIREBASE...
                auth.createUserWithEmailAndPassword(email, password)
                    // ... (sisanya sama kayak kodemu)
                    .addOnCompleteListener(this) { task ->
                        if (task.isSuccessful) {
                            // Berhasil Daftar
                            Toast.makeText(this, "Register Berhasil! Silakan Login.", Toast.LENGTH_SHORT).show()

                            // Langsung arahkan ke halaman Login
                            val intent = Intent(this, LoginActivity::class.java)
                            startActivity(intent)
                            finish()
                        } else {
                            // Gagal (Misal: Email sudah terdaftar atau format salah)
                            Toast.makeText(this, "Gagal: ${task.exception?.message}", Toast.LENGTH_LONG).show()
                        }
                    }
            }
        }
    }
}