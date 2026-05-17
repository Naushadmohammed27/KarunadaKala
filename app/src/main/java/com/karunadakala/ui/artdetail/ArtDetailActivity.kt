package com.karunadakala.ui.artdetail

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.karunadakala.data.DataRepository
import com.karunadakala.databinding.ActivityArtDetailBinding

class ArtDetailActivity : AppCompatActivity() {

    private lateinit var binding: ActivityArtDetailBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityArtDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val artId = intent.getStringExtra("art_id") ?: return
        val art = DataRepository.getArtById(artId) ?: return

        // Toolbar
        setSupportActionBar(binding.toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.title = art.name

        // Bind data
        binding.tvEmoji.text = art.emoji
        binding.tvArtName.text = art.name
        binding.tvCategory.text = art.category.replaceFirstChar { it.uppercase() }
        binding.tvRegion.text = "📍 ${art.region}"
        binding.tvFullDesc.text = art.fullDesc
        binding.tvHistory.text = art.history
        binding.tvVideoTitle.text = "▶️ ${art.videoTitle}"
        if (art.hasGiTag) {
            binding.tvGiTag.visibility = android.view.View.VISIBLE
            binding.tvGiTag.text = "✓ GI Tagged — Geographical Indication Protected"
        } else {
            binding.tvGiTag.visibility = android.view.View.GONE
        }
    }

    override fun onSupportNavigateUp(): Boolean {
        onBackPressedDispatcher.onBackPressed()
        return true
    }
}
