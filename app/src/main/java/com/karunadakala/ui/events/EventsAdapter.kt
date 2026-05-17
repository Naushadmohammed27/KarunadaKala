package com.karunadakala.ui.events

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.karunadakala.R
import com.karunadakala.databinding.ItemEventBinding
import com.karunadakala.model.Event

class EventsAdapter(
    private var events: List<Event>
) : RecyclerView.Adapter<EventsAdapter.ViewHolder>() {

    inner class ViewHolder(val binding: ItemEventBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemEventBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val event = events[position]
        val dateParts = event.date.split(" ")
        holder.binding.apply {
            tvEventEmoji.text = event.emoji
            
            Glide.with(root.context)
                .load(event.imageUrl)
                .centerCrop()
                .placeholder(R.color.background)
                .into(ivEventImage)

            tvDay.text = dateParts[0]
            tvMonth.text = if (dateParts.size > 1) dateParts[1] else ""
            tvEventName.text = event.name
            tvEventVenue.text = "📍 ${event.venue}"
            tvEventTime.text = "🕐 ${event.time}"
            tvEventDesc.text = event.desc
            tvPrice.text = event.price
            if (event.isFree) {
                tvPrice.setBackgroundResource(R.drawable.tag_free_bg)
            } else {
                tvPrice.setBackgroundResource(R.drawable.tag_paid_bg)
            }
            tvEventType.text = event.type.replaceFirstChar { it.uppercase() }
        }
    }

    override fun getItemCount() = events.size

    fun updateList(newList: List<Event>) {
        events = newList
        notifyDataSetChanged()
    }
}
