package com.pmobtugasakhir.growden

import android.content.Intent
import android.graphics.Color
import android.os.Bundle
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.ListView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.pmobtugasakhir.growden.R

class PaymentMethodActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_payment_method)

        val tvTitle = findViewById<TextView>(R.id.tvTitleMethod)
        val listView = findViewById<ListView>(R.id.listViewMetode)

        // 1. Terima Data Pembayaran + Data Produk
        val tipe = intent.getStringExtra("TIPE_PEMBAYARAN") ?: "BANK"
        val totalHarga = intent.getIntExtra("TOTAL_HARGA", 0)
        val namaProduk = intent.getStringExtra("NAMA_PRODUK") ?: "Produk"
        val gambarId = intent.getIntExtra("GAMBAR_ID", 0)

        // 2. Tentukan List
        val dataList = if (tipe == "BANK") {
            tvTitle.text = "Pilih Bank Transfer"
            listOf("Bank BCA", "Bank Mandiri", "Bank BRI", "Bank BNI", "Bank BSI", "CIMB Niaga")
        } else {
            tvTitle.text = "Pilih E-Wallet"
            listOf("Dana", "OVO", "Gopay", "ShopeePay", "LinkAja")
        }

        // 3. Adapter
        val adapter = object : ArrayAdapter<String>(this, android.R.layout.simple_list_item_1, dataList) {
            override fun getView(position: Int, convertView: View?, parent: ViewGroup): View {
                val view = super.getView(position, convertView, parent)
                val textView = view.findViewById<TextView>(android.R.id.text1)
                textView.setTextColor(Color.BLACK)
                return view
            }
        }
        listView.adapter = adapter

        // 4. Klik Item
        listView.setOnItemClickListener { _, _, position, _ ->
            val namaPenyedia = dataList[position]

            val intentKeInstruksi = Intent(this, PaymentInstructionActivity::class.java)

            // OPER SEMUA DATA KE INTRUKSI
            intentKeInstruksi.putExtra("METODE", tipe)
            intentKeInstruksi.putExtra("PENYEDIA", namaPenyedia)
            intentKeInstruksi.putExtra("TOTAL_HARGA", totalHarga)
            intentKeInstruksi.putExtra("NAMA_PRODUK", namaProduk) // Oper lagi
            intentKeInstruksi.putExtra("GAMBAR_ID", gambarId) // Oper lagi

            startActivity(intentKeInstruksi)
        }
    }
}