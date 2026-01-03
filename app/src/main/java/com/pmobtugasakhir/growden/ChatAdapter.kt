package com.pmobtugasakhir.growden

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class ChatAdapter(private val chatList: List<ChatModel>) :
    RecyclerView.Adapter<ChatAdapter.ChatViewHolder>() {

    // Menentukan ID untuk tipe chat
    private val TYPE_LEFT = 0  // Penjual
    private val TYPE_RIGHT = 1 // Pembeli (Kamu)

    class ChatViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val messageText: TextView = view.findViewById(R.id.tvMessage)
        val timeText: TextView = view.findViewById(R.id.tvTime)
    }

    override fun getItemViewType(position: Int): Int {
        // Jika isSeller true, maka pakai layout kiri
        return if (chatList[position].isSeller) TYPE_LEFT else TYPE_RIGHT
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ChatViewHolder {
        val layout = if (viewType == TYPE_LEFT) {
            R.layout.item_chat_left
        } else {
            R.layout.item_chat_right
        }
        val view = LayoutInflater.from(parent.context).inflate(layout, parent, false)
        return ChatViewHolder(view)
    }

    override fun onBindViewHolder(holder: ChatViewHolder, position: Int) {
        val chat = chatList[position]
        holder.messageText.text = chat.message
        holder.timeText.text = chat.time
    }

    override fun getItemCount() = chatList.size
}