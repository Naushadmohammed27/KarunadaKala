package com.karunadakala.ui.explore

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.karunadakala.databinding.ItemArtGridBinding
import com.karunadakala.model.ArtForm

class ArtGridAdapter(
    private var artForms: List<ArtForm>,
    private val onItemClick: (ArtForm) -> Unit
) : RecyclerView.Adapter<ArtGridAdapter.ViewHolder>() {

    inner class ViewHolder(val binding: ItemArtGridBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemArtGridBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val art = artForms[position]
        holder.binding.apply {
            tvArtEmoji.text = art.emoji
            tvArtName.text = art.name
            tvArtRegion.text = art.region.split("—")[0].trim()
            tvCategory.text = art.category.replaceFirstChar { it.uppercase() }
            tvGiTag.visibility = if (art.hasGiTag) android.view.View.VISIBLE else android.view.View.GONE
            root.setOnClickListener { onItemClick(art) }
        }
    }

    override fun getItemCount() = artForms.size

    fun updateList(newList: List<ArtForm>) {
        artForms = newList
        notifyDataSetChanged()
    }
}
