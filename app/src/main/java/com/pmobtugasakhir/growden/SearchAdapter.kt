package com.pmobtugasakhir.growden

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class SearchAdapter(
    private var listProduk: List<ProdukModel>,
    private val onItemClick: (ProdukModel) -> Unit
) : RecyclerView.Adapter<SearchAdapter.SearchViewHolder>() {

    class SearchViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val img: ImageView = itemView.findViewById(R.id.imgProdukSearch)
        val nama: TextView = itemView.findViewById(R.id.tvNamaSearch)
        val harga: TextView = itemView.findViewById(R.id.tvHargaSearch)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): SearchViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_search_result, parent, false)
        return SearchViewHolder(view)
    }

    override fun onBindViewHolder(holder: SearchViewHolder, position: Int) {
        val item = listProduk[position]
        holder.nama.text = item.nama
        holder.harga.text = "Rp ${item.harga}"
        holder.img.setImageResource(item.gambar)

        holder.itemView.setOnClickListener {
            onItemClick(item)
        }
    }

    override fun getItemCount() = listProduk.size

    // Fungsi untuk update data saat mengetik
    fun updateList(newList: List<ProdukModel>) {
        listProduk = newList
        notifyDataSetChanged()
    }
}