package com.pmobtugasakhir.growden

import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.pmobtugasakhir.growden.MyOrdersActivity
import com.pmobtugasakhir.growden.R
import java.text.NumberFormat
import java.text.SimpleDateFormat
import java.util.*
import kotlin.random.Random

class PaymentInstructionActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_payment_instruction)

        // 1. Inisialisasi Komponen
        val tvTotal = findViewById<TextView>(R.id.tvTotalBayar)
        val tvPenyedia = findViewById<TextView>(R.id.tvNamaPenyedia)
        val tvNoVa = findViewById<TextView>(R.id.tvNoVa)
        val tvLabelNoRek = findViewById<TextView>(R.id.tvLabelNoRek)
        val tvPetunjuk = findViewById<TextView>(R.id.tvPetunjuk)
        val tvTenggat = findViewById<TextView>(R.id.tvTenggatWaktu)
        val ivQrCode = findViewById<ImageView>(R.id.ivQrCode)
        val btnSalin = findViewById<Button>(R.id.btnSalin)
        val btnSelesai = findViewById<Button>(R.id.btnSelesai)

        // 2. Terima Data dari Intent (Data Pembayaran & Data Produk)
        val total = intent.getIntExtra("TOTAL_HARGA", 0)
        val penyedia = intent.getStringExtra("PENYEDIA") ?: "Pembayaran"
        val metode = intent.getStringExtra("METODE") ?: "TRANSFER"

        // Data Produk untuk diteruskan ke halaman "Pesanan Saya"
        val namaProduk = intent.getStringExtra("NAMA_PRODUK") ?: "Produk Tanaman"
        val gambarProduk = intent.getIntExtra("GAMBAR_ID", R.drawable.produk1)

        // 3. Tampilkan Data & Format Rupiah
        tvPenyedia.text = penyedia
        val localeID = Locale("in", "ID")
        val formatRupiah = NumberFormat.getCurrencyInstance(localeID)
        tvTotal.text = formatRupiah.format(total).replace("Rp", "Rp ").replace(",00", "")

        // 4. Logika Tenggat Waktu (24 Jam)
        val calendar = Calendar.getInstance()
        calendar.add(Calendar.DAY_OF_YEAR, 1)
        val sdf = SimpleDateFormat("dd MMM yyyy, HH:mm", Locale("id", "ID"))
        tvTenggat?.text = "Bayar sebelum: ${sdf.format(calendar.time)} WIB"

        // 5. Logika Tampilan (QRIS vs TRANSFER)
        if (metode == "QRIS") {
            tvLabelNoRek.text = "Metode Scan"
            tvNoVa.text = "SILAKAN SCAN KODE QR"
            ivQrCode?.visibility = View.VISIBLE
            btnSalin?.visibility = View.GONE

            tvPetunjuk.text = "1. Buka aplikasi e-wallet (Dana/OVO/GoPay/M-Banking).\n" +
                    "2. Pilih menu Scan / Bayar.\n" +
                    "3. Scan kode QR di atas.\n" +
                    "4. Pastikan nominal sesuai: Rp $total\n" +
                    "5. Masukkan PIN dan transaksi selesai."
        } else {
            tvLabelNoRek.text = "No. Virtual Account"
            ivQrCode?.visibility = View.GONE
            btnSalin?.visibility = View.VISIBLE

            val randomVA = "880" + Random.nextLong(1000000000, 9999999999).toString()
            tvNoVa.text = randomVA

            tvPetunjuk.text = "1. Masuk ke aplikasi $penyedia Anda.\n" +
                    "2. Pilih menu Transfer > Virtual Account.\n" +
                    "3. Masukkan nomor VA: $randomVA.\n" +
                    "4. Periksa apakah nominal sudah benar.\n" +
                    "5. Masukkan PIN Anda dan simpan bukti transfer."
        }

        // 6. Fitur Salin Nomor
        btnSalin.setOnClickListener {
            val clipboard = getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
            val clip = ClipData.newPlainText("No Transaksi", tvNoVa.text)
            clipboard.setPrimaryClip(clip)
            Toast.makeText(this, "Nomor berhasil disalin!", Toast.LENGTH_SHORT).show()
        }

        // 7. Tombol Selesai (PINDAH KE PESANAN SAYA)
        btnSelesai.setOnClickListener {
            Toast.makeText(this, "Pembayaran dikonfirmasi!", Toast.LENGTH_SHORT).show()

            val intent = Intent(this, MyOrdersActivity::class.java)
            // Kirim data barang ke halaman MyOrdersActivity
            intent.putExtra("NAMA_PRODUK", namaProduk)
            intent.putExtra("TOTAL_HARGA", total)
            intent.putExtra("GAMBAR_ID", gambarProduk)

            // FLAG CLEAR TASK agar user tidak bisa 'Back' ke halaman instruksi bayar lagi
            intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
            startActivity(intent)
        }
    }
}