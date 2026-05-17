package com.karunadakala.ui.adapters

import android.graphics.Color
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.karunadakala.databinding.ItemArtisanListBinding
import com.karunadakala.model.Artisan

class ArtisanListAdapter(
    private val onItemClick: (Artisan) -> Unit,
    private val onCallClick: (Artisan) -> Unit
) : ListAdapter<Artisan, ArtisanListAdapter.ViewHolder>(DiffCallback) {

    class ViewHolder(private val binding: ItemArtisanListBinding) :
        RecyclerView.ViewHolder(binding.root) {
        fun bind(artisan: Artisan, onClick: (Artisan) -> Unit, onCall: (Artisan) -> Unit) {
            binding.name.text = artisan.name
            binding.artForm.text = artisan.artForm
            binding.district.text = artisan.district
            binding.ratingText.text = artisan.rating.toString()
            val typeColor = when (artisan.type) {
                "WORKSHOP"    -> "#FBDB00"
                "PERFORMANCE" -> "#CC0000"
                "ARTISAN"     -> "#FF6B00"
                "SHOP"        -> "#00AA44"
                else          -> "#999999"
            }
            binding.typeIndicator.setBackgroundColor(Color.parseColor(typeColor))
            binding.root.setOnClickListener { onClick(artisan) }
            binding.btnCall.setOnClickListener { onCall(artisan) }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int) =
        ViewHolder(ItemArtisanListBinding.inflate(LayoutInflater.from(parent.context), parent, false))

    override fun onBindViewHolder(holder: ViewHolder, position: Int) =
        holder.bind(getItem(position), onItemClick, onCallClick)

    object DiffCallback : DiffUtil.ItemCallback<Artisan>() {
        override fun areItemsTheSame(o: Artisan, n: Artisan) = o.id == n.id
        override fun areContentsTheSame(o: Artisan, n: Artisan) = o == n
    }
}
