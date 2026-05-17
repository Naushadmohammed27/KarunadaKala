package com.karunadakala.ui.home

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.karunadakala.databinding.ItemArtisanHomeBinding
import com.karunadakala.databinding.ItemEventPreviewBinding
import com.karunadakala.model.Artisan
import com.karunadakala.model.Event

// ===== Artisan Home Adapter =====
class ArtisanHomeAdapter(
    private val artisans: List<Artisan>,
    private val onCallClick: (Artisan) -> Unit
) : RecyclerView.Adapter<ArtisanHomeAdapter.ViewHolder>() {

    inner class ViewHolder(val binding: ItemArtisanHomeBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemArtisanHomeBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val artisan = artisans[position]
        holder.binding.apply {
            tvArtisanEmoji.text = artisan.emoji
            tvArtisanName.text = artisan.name
            tvArtisanArt.text = artisan.artForm
            tvArtisanDistrict.text = "📍 ${artisan.district}"
            btnCall.setOnClickListener { onCallClick(artisan) }
        }
    }

    override fun getItemCount() = artisans.size
}

// ===== Event Preview Adapter =====
class EventPreviewAdapter(
    private val events: List<Event>,
    private val onEventClick: () -> Unit
) : RecyclerView.Adapter<EventPreviewAdapter.ViewHolder>() {

    inner class ViewHolder(val binding: ItemEventPreviewBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemEventPreviewBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val event = events[position]
        val dateParts = event.date.split(" ")
        holder.binding.apply {
            Glide.with(root.context)
                .load(event.imageUrl)
                .centerCrop()
                .placeholder(com.karunadakala.R.color.background)
                .into(ivEventImage)

            tvDay.text = dateParts[0]
            tvMonth.text = if (dateParts.size > 1) dateParts[1] else ""
            tvEventName.text = event.name
            tvEventVenueTime.text = "${event.venue} · ${event.time}"
            tvPrice.text = event.price
            tvPrice.setBackgroundColor(
                if (event.isFree)
                    holder.itemView.context.getColor(com.karunadakala.R.color.green_light)
                else
                    holder.itemView.context.getColor(com.karunadakala.R.color.karnataka_red)
            )
            root.setOnClickListener { onEventClick() }
        }
    }

    override fun getItemCount() = events.size
}
