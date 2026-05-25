package com.example.stageview.ui.venue

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.stageview.R

class SectionAdapter(
    private val sections: List<String>,
    private val onSectionClick: (String) -> Unit
) : RecyclerView.Adapter<SectionAdapter.SectionViewHolder>() {

    class SectionViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val tvSection: TextView = view.findViewById(R.id.tvSectionName)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): SectionViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_section, parent, false)
        return SectionViewHolder(view)
    }

    override fun onBindViewHolder(holder: SectionViewHolder, position: Int) {
        val section = sections[position]
        holder.tvSection.text = section
        holder.itemView.setOnClickListener { onSectionClick(section) }
    }

    override fun getItemCount() = sections.size
}