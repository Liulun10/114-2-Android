package com.example.stageview.ui.venue

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.stageview.R
import com.example.stageview.data.model.SeatPhoto

class PhotoAdapter(private val photos: List<SeatPhoto>) :
    RecyclerView.Adapter<PhotoAdapter.PhotoViewHolder>() {

    class PhotoViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val ivPhoto: ImageView = view.findViewById(R.id.ivSeatPhoto)
        val tvRow: TextView = view.findViewById(R.id.tvRow)
        val tvEvent: TextView = view.findViewById(R.id.tvEvent)
        val tvRating: TextView = view.findViewById(R.id.tvRating)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PhotoViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_photo, parent, false)
        return PhotoViewHolder(view)
    }

    override fun onBindViewHolder(holder: PhotoViewHolder, position: Int) {
        val photo = photos[position]
        holder.tvRow.text = photo.row
        holder.tvEvent.text = photo.eventName
        holder.tvRating.text = "⭐ ${photo.rating}"
        Glide.with(holder.itemView.context)
            .load(photo.imageUrl)
            .placeholder(R.drawable.ic_launcher_background)
            .into(holder.ivPhoto)
    }

    override fun getItemCount() = photos.size
}