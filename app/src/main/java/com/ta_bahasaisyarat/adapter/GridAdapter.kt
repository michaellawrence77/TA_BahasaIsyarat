package com.ta_bahasaisyarat.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.ta_bahasaisyarat.R
import com.ta_bahasaisyarat.model.GridItem
import com.bumptech.glide.Glide
import com.bumptech.glide.load.engine.DiskCacheStrategy

class GridAdapter(private val items: List<GridItem>) :
    RecyclerView.Adapter<GridAdapter.ViewHolder>() {

    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val image: ImageView = view.findViewById(R.id.imgGesture)
        val text: TextView = view.findViewById(R.id.txtGesture)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_grid, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val item = items[position]

        // 🔥 INI KUNCI UTAMA: AMAN UNTUK GAMBAR BESAR
        Glide.with(holder.itemView.context)
            .load(item.imageResId)
            .override(200, 200)              // BATASI UKURAN BITMAP
            .centerInside()
            .diskCacheStrategy(DiskCacheStrategy.ALL)
            .into(holder.image)

        holder.text.text = item.label
    }

    override fun getItemCount(): Int = items.size
}