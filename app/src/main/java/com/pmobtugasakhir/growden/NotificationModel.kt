package com.pmobtugasakhir.growden

data class NotificationModel(
    val judul: String,
    val pesan: String,
    val waktu: String,
    val iconRes: Int // Untuk ikon notifikasi (misal: ikon promo atau ikon pesanan)
)