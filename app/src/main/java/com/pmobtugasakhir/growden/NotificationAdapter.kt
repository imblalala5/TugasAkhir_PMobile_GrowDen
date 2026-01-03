package com.pmobtugasakhir.growden

import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class NotificationAdapter(private val listNotif: List<NotificationModel>) :
    RecyclerView.Adapter<NotificationAdapter.NotifViewHolder>() {

    // ViewHolder untuk menghubungkan variabel dengan ID di XML
    class NotifViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val title: TextView = view.findViewById(R.id.tvNotifTitle)
        val message: TextView = view.findViewById(R.id.tvNotifMessage)
        val time: TextView = view.findViewById(R.id.tvNotifTime)
        val icon: ImageView = view.findViewById(R.id.ivNotifIcon)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): NotifViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_notification, parent, false)
        return NotifViewHolder(view)
    }

    override fun onBindViewHolder(holder: NotifViewHolder, position: Int) {
        val notif = listNotif[position]

        // Mengisi data ke dalam View
        holder.title.text = notif.judul
        holder.message.text = notif.pesan
        holder.time.text = notif.waktu
        holder.icon.setImageResource(notif.iconRes)

        // Fitur Baru: Menambahkan Click Listener pada setiap baris notifikasi
        holder.itemView.setOnClickListener {
            val context = holder.itemView.context
            val intent = Intent(context, NotificationDetailActivity::class.java)

            // Mengirim data ke NotificationDetailActivity agar bisa ditampilkan satu per satu
            intent.putExtra("EXTRA_TITLE", notif.judul)
            intent.putExtra("EXTRA_MESSAGE", notif.pesan)
            intent.putExtra("EXTRA_TIME", notif.waktu)

            context.startActivity(intent)
        }
    }

    override fun getItemCount() = listNotif.size
}