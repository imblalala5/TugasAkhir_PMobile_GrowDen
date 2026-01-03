package com.pmobtugasakhir.growden

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.pmobtugasakhir.growden.RegisterActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        val emailEditText = findViewById<EditText>(R.id.emailEditText)
        val passwordEditText = findViewById<EditText>(R.id.PasseditText)
        val loginButton = findViewById<Button>(R.id.loginButton)
        val btnRegister = findViewById<Button>(R.id.ButtonRegis)

        // --- LOGIKA LOGIN ---
        loginButton.setOnClickListener {
            val inputEmail = emailEditText.text.toString().trim()
            val inputPassword = passwordEditText.text.toString().trim()

            // 1. Ambil data yang tersimpan di memori HP
            val sharedPref = getSharedPreferences("DataPengguna", Context.MODE_PRIVATE)

            // Default value "" artinya jika belum ada data register, anggap kosong
            val registeredEmail = sharedPref.getString("kunci_email", "")
            val registeredPassword = sharedPref.getString("kunci_password", "")

            // 2. Cek apakah Input User SAMA DENGAN Data Tersimpan
            if (registeredEmail != "" && inputEmail == registeredEmail && inputPassword == registeredPassword) {
                // Login SUKSES pakai akun hasil Register
                Toast.makeText(this, "Login Berhasil!", Toast.LENGTH_SHORT).show()
                val intent = Intent(this, DashboardActivity::class.java)
                startActivity(intent)
                finish()

                // 3. (Opsional) Tetap izinkan admin bawaan login
            } else if (inputEmail == "user@gmail.com" && inputPassword == "1234") {
                Toast.makeText(this, "Login Admin Berhasil!", Toast.LENGTH_SHORT).show()
                val intent = Intent(this, DashboardActivity::class.java)
                startActivity(intent)
                finish()

            } else {
                // Login GAGAL
                Toast.makeText(this, "Email atau Password Salah!", Toast.LENGTH_SHORT).show()
            }
        }

        // --- PINDAH KE HALAMAN REGISTER ---
        btnRegister.setOnClickListener {
            val intent = Intent(this, RegisterActivity::class.java)
            startActivity(intent)
        }
    }
}