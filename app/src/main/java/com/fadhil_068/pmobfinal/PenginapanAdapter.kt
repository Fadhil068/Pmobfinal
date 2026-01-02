package com.fadhil_068.pmobfinal

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.fadhil_068.pmobfinal.databinding.ItemPenginapanBinding
import java.text.NumberFormat
import java.util.Locale

class PenginapanAdapter(
    private val list: List<Penginapan>,
    private val onClick: (Penginapan) -> Unit
) : RecyclerView.Adapter<PenginapanAdapter.ViewHolder>() {

    inner class ViewHolder(val binding: ItemPenginapanBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemPenginapanBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val item = list[position]
        with(holder.binding) {
            tvNama.text = item.nama
            tvAlamat.text = item.alamat

            val hargaLong = item.harga.replace("[^\\d]".toRegex(), "").toLongOrNull() ?: 0L
            val formatter = NumberFormat.getCurrencyInstance(Locale("in", "ID"))
            tvHarga.text = "${formatter.format(hargaLong).replace(",00", "")}/malam"

            if (item.fotoDrawable != 0) {
                ivFoto.setImageResource(item.fotoDrawable)
            } else {
                ivFoto.setImageResource(R.drawable.placeholder_hotel)
            }

            root.setOnClickListener { onClick(item) }
        }
    }

    override fun getItemCount() = list.size
}