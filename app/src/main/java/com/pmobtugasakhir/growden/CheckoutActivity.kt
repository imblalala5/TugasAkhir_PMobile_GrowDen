package com.pmobtugasakhir.growden

import android.content.Intent
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import com.pmobtugasakhir.growden.PaymentInstructionActivity
import com.pmobtugasakhir.growden.PaymentMethodActivity
import java.text.NumberFormat
import java.util.Locale

class CheckoutActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_checkout)

        // 1. INISIALISASI
        val imgProduk = findViewById<ImageView>(R.id.imgCheckout)
        val tvNama = findViewById<TextView>(R.id.tvNamaCheckout)
        val tvQty = findViewById<TextView>(R.id.tvQtyCheckout)
        val tvTotal = findViewById<TextView>(R.id.tvTotalCheckout)
        val tvFinalPrice = findViewById<TextView>(R.id.tvFinalPrice)
        val btnPay = findViewById<Button>(R.id.btnPayNow)
        val btnBack = findViewById<ImageView>(R.id.btnBackCheckout)
        val etAlamat = findViewById<EditText>(R.id.etAlamatLengkap)
        val radioGroup = findViewById<RadioGroup>(R.id.radioGroupPembayaran)

        // 2. TERIMA DATA
        val nama = intent.getStringExtra("NAMA_PRODUK") ?: "Produk"
        val totalHarga = intent.getIntExtra("TOTAL_HARGA", 0)
        val quantity = intent.getIntExtra("JUMLAH_ITEM", 1)
        val gambarId = intent.getIntExtra("GAMBAR_ID", 0)

        // 3. TAMPILKAN DATA
        tvNama.text = nama
        tvQty.text = "$quantity Item"
        val localeID = Locale("in", "ID")
        val formatRupiah = NumberFormat.getCurrencyInstance(localeID)
        val hargaString = formatRupiah.format(totalHarga).replace("Rp", "Rp ").replace(",00", "")
        tvTotal.text = hargaString
        tvFinalPrice.text = hargaString
        if (gambarId != 0) imgProduk.setImageResource(gambarId)

        // 4. TOMBOL BACK
        btnBack.setOnClickListener { finish() }

        // 5. TOMBOL BUAT PESANAN
        btnPay.setOnClickListener {
            val alamatInput = etAlamat.text.toString()
            val selectedPaymentId = radioGroup.checkedRadioButtonId

            if (alamatInput.isEmpty()) {
                etAlamat.error = "Alamat pengiriman wajib diisi!"
                return@setOnClickListener
            }
            if (selectedPaymentId == -1) {
                Toast.makeText(this, "Mohon pilih metode pembayaran", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            when (selectedPaymentId) {
                R.id.rbCOD -> {
                    // Jika COD, kita juga arahkan ke MyOrders agar user bisa lihat pesanannya
                    val intent = Intent(this, MyOrdersActivity::class.java)
                    intent.putExtra("NAMA_PRODUK", nama)
                    intent.putExtra("TOTAL_HARGA", totalHarga)
                    intent.putExtra("GAMBAR_ID", gambarId)
                    startActivity(intent)
                    finish()
                }
                R.id.rbTransfer -> bukaHalamanPilihMetode("BANK", totalHarga, nama, gambarId)
                R.id.rbEwallet -> bukaHalamanPilihMetode("EWALLET", totalHarga, nama, gambarId)
                R.id.rbQRIS -> bukaHalamanInstruksi("QRIS", "QRIS (Scan Barcode)", totalHarga, nama, gambarId)
            }
        }
    }

    private fun bukaHalamanPilihMetode(tipe: String, total: Int, nama: String, gambar: Int) {
        val intent = Intent(this, PaymentMethodActivity::class.java)
        intent.putExtra("TIPE_PEMBAYARAN", tipe)
        intent.putExtra("TOTAL_HARGA", total)
        intent.putExtra("NAMA_PRODUK", nama) // TAMBAHKAN INI
        intent.putExtra("GAMBAR_ID", gambar) // TAMBAHKAN INI
        startActivity(intent)
    }

    private fun bukaHalamanInstruksi(metode: String, penyedia: String, total: Int, nama: String, gambar: Int) {
        val intent = Intent(this, PaymentInstructionActivity::class.java)
        intent.putExtra("METODE", metode)
        intent.putExtra("PENYEDIA", penyedia)
        intent.putExtra("TOTAL_HARGA", total)
        intent.putExtra("NAMA_PRODUK", nama) // TAMBAHKAN INI
        intent.putExtra("GAMBAR_ID", gambar) // TAMBAHKAN INI
        startActivity(intent)
        finish()
    }
}