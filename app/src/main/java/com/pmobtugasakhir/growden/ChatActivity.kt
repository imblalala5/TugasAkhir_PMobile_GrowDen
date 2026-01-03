package com.pmobtugasakhir.growden

import android.os.Bundle
import android.widget.EditText
import android.widget.ImageButton
import android.widget.ImageView
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class ChatActivity : AppCompatActivity() {

    private lateinit var chatAdapter: ChatAdapter
    private val listChat = mutableListOf<ChatModel>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_chat)

        // 1. Inisialisasi Tombol Kembali (Opsional jika ada di XML)
        val btnBack = findViewById<ImageView>(R.id.btnBackChat)
        btnBack?.setOnClickListener { finish() }

        // 2. Siapkan Data Simulasi (Seperti Shopee)
        isiChatSimulasi()

        // 3. Setup RecyclerView
        val rvChat = findViewById<RecyclerView>(R.id.rvChat)
        chatAdapter = ChatAdapter(listChat)

        rvChat.layoutManager = LinearLayoutManager(this).apply {
            stackFromEnd = true // Membuat chat mulai dari bawah seperti aplikasi aslinya
        }
        rvChat.adapter = chatAdapter

        // 4. Logika Tombol Kirim Pesan
        val etMessage = findViewById<EditText>(R.id.etChatInput)
        val btnSend = findViewById<ImageButton>(R.id.btnSendChat)

        btnSend.setOnClickListener {
            val pesan = etMessage.text.toString()
            if (pesan.isNotEmpty()) {
                // Tambah pesan baru ke list (sebagai pembeli/isSeller = false)
                listChat.add(ChatModel("Anda", pesan, "10:10", false))

                // Refresh adapter agar pesan baru muncul
                chatAdapter.notifyItemInserted(listChat.size - 1)
                rvChat.scrollToPosition(listChat.size - 1)

                // Kosongkan kolom input
                etMessage.setText("")
            }
        }
    }

    private fun isiChatSimulasi() {
        listChat.add(ChatModel("Admin GrowDen", "Selamat datang di GrowDen Store! Ada yang bisa kami bantu?", "09:00", true))
        listChat.add(ChatModel("Anda", "Halo, apakah tanaman Monstera ready?", "09:05", false))
        listChat.add(ChatModel("Admin GrowDen", "Ready kak! Silahkan dipesan sebelum kehabisan ya.", "09:06", true))
    }
}