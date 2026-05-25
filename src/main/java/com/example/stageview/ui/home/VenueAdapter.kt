package com.example.stageview.ui.home

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.stageview.R
import com.example.stageview.data.model.Venue

class VenueAdapter(
    private val venues: List<Venue>,
    private val onVenueClick: (Venue) -> Unit
) : RecyclerView.Adapter<VenueAdapter.VenueViewHolder>() {

    class VenueViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val tvName: TextView = view.findViewById(R.id.tvVenueName)
        val tvCity: TextView = view.findViewById(R.id.tvVenueCity)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VenueViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_venue, parent, false)
        return VenueViewHolder(view)
    }

    override fun onBindViewHolder(holder: VenueViewHolder, position: Int) {
        val venue = venues[position]
        holder.tvName.text = venue.name
        holder.tvCity.text = venue.city
        holder.itemView.setOnClickListener { onVenueClick(venue) }
    }

    override fun getItemCount() = venues.size
}