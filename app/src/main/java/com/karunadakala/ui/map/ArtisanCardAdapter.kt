package com.karunadakala.ui.map

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.karunadakala.R
import com.karunadakala.databinding.ItemArtisanCardBinding
import com.karunadakala.model.Artisan

class ArtisanCardAdapter(
    private val artisans: List<Artisan>,
    private val onCallClick: (Artisan) -> Unit
) : RecyclerView.Adapter<ArtisanCardAdapter.ViewHolder>() {

    inner class ViewHolder(val binding: ItemArtisanCardBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemArtisanCardBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val artisan = artisans[position]
        holder.binding.apply {
            tvEmoji.text = artisan.emoji
            tvName.text = artisan.name
            tvArt.text = artisan.artForm
            tvDistrict.text = "📍 ${artisan.district}"
            tvDesc.text = artisan.description
            tvType.text = when (artisan.type) {
                "WORKSHOP" -> "🔧 Workshop"
                "PERFORMANCE" -> "🎭 Performance"
                else -> "🎨 Craft"
            }
            tvGiTag.visibility = if (artisan.productsAvailable) android.view.View.VISIBLE else android.view.View.GONE
            btnCall.setOnClickListener { onCallClick(artisan) }
        }
    }

    override fun getItemCount() = artisans.size
}
