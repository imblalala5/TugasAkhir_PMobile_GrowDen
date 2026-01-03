package com.pmobtugasakhir.growden

import android.os.Bundle
import android.widget.ImageButton
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class NotificationDetailActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_notification_detail)

        // Ambil data dari Intent
        val judul = intent.getStringExtra("EXTRA_TITLE")
        val pesan = intent.getStringExtra("EXTRA_MESSAGE")
        val waktu = intent.getStringExtra("EXTRA_TIME")

        // Hubungkan ke View
        findViewById<TextView>(R.id.tvDetailTitle).text = judul
        findViewById<TextView>(R.id.tvDetailMessage).text = pesan
        findViewById<TextView>(R.id.tvDetailTime).text = waktu

        findViewById<ImageButton>(R.id.btnBackDetail).setOnClickListener {
            finish()
        }
    }
}