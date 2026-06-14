package com.telecom.events.ui

import android.graphics.Color
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.telecom.events.adapter.SubActivityAdapter
import com.telecom.events.databinding.ActivityDetailBinding
import com.telecom.events.model.EventRepository

class DetailActivity : AppCompatActivity() {

    private lateinit var binding: ActivityDetailBinding
    private lateinit var adapter: SubActivityAdapter

    companion object {
        const val EXTRA_EVENT_ID = "extra_event_id"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val eventId = intent.getIntExtra(EXTRA_EVENT_ID, -1)
        val event = EventRepository.getEvents().find { it.id == eventId } ?: run {
            finish()
            return
        }

        val color = Color.parseColor(event.colorHex)

        with(binding) {
            // Header
            headerBanner.setBackgroundColor(color)
            tvDetailEmoji.text = event.emoji
            tvDetailTitle.text = event.title
            tvDetailSubtitle.text = event.subtitle
            tvDetailDateRange.text = "📅 ${event.dateRange}"
            tvDetailDescription.text = event.description
            tvSubCount.text = "${event.subActivities.size} activités au programme"
            tvSubCount.setTextColor(color)
            dividerHeader.setBackgroundColor(color)

            // Back button
            btnBack.setOnClickListener { 
                finish()
                overridePendingTransition(android.R.anim.slide_in_left, android.R.anim.slide_out_right)
            }
            btnBack.setColorFilter(Color.WHITE)

            // RecyclerView
            val mutableSubs = event.subActivities.toMutableList()
            adapter = SubActivityAdapter(mutableSubs, event.colorHex) { sub, pos ->
                val msg = if (sub.isRegistered) 
                    "✓ Inscription confirmée : ${sub.title}" 
                else 
                    "Inscription annulée : ${sub.title}"
                Toast.makeText(this@DetailActivity, msg, Toast.LENGTH_SHORT).show()
            }
            rvSubActivities.layoutManager = LinearLayoutManager(this@DetailActivity)
            rvSubActivities.adapter = adapter
        }

        animateContent()
    }

    private fun animateContent() {
        binding.headerBanner.alpha = 0f
        binding.headerBanner.animate().alpha(1f).setDuration(300).start()
        binding.scrollContent.alpha = 0f
        binding.scrollContent.animate().alpha(1f).setDuration(400).setStartDelay(150).start()
    }

    override fun onBackPressed() {
        super.onBackPressed()
        overridePendingTransition(android.R.anim.slide_in_left, android.R.anim.slide_out_right)
    }
}
