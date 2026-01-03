package com.pmobtugasakhir.growden

import android.os.Bundle
import android.widget.ImageButton
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class NotificationActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_notifications)

        // 1. Logika Tombol Kembali (Gunakan finish agar lebih efisien)
        val backButton = findViewById<ImageButton>(R.id.backButton)
        backButton?.setOnClickListener {
            finish()
        }

        // 2. Inisialisasi RecyclerView
        val rvNotifications = findViewById<RecyclerView>(R.id.rvNotifications)
        rvNotifications.layoutManager = LinearLayoutManager(this)

        // 3. Menyiapkan Data Dummy (Simulasi Notifikasi)
        val listData = mutableListOf<NotificationModel>()
        listData.add(NotificationModel(
            "Pesanan Terkonfirmasi",
            "Pembayaran untuk Spider Plant telah kami terima.",
            "10:30",
            R.drawable.ic_notifications
        ))
        listData.add(NotificationModel(
            "Promo Spesial",
            "Diskon 30% untuk koleksi Monstera khusus hari ini!",
            "08:00",
            R.drawable.ic_notifications
        ))
        listData.add(NotificationModel(
            "Tips GrowDen",
            "Jangan lupa memberikan sinar matahari pagi untuk sukulenmu.",
            "Yesterday",
            R.drawable.ic_notifications
        ))

        // 4. Memasang Adapter ke RecyclerView
        val adapter = NotificationAdapter(listData)
        rvNotifications.adapter = adapter
    }
}