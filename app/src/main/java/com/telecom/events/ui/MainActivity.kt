package com.telecom.events.ui

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.telecom.events.adapter.EventAdapter
import com.telecom.events.databinding.ActivityMainBinding
import com.telecom.events.model.Event
import com.telecom.events.model.EventRepository

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var adapter: EventAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupRecyclerView()
        animateHeader()
    }

    private fun setupRecyclerView() {
        val events = EventRepository.getEvents()
        adapter = EventAdapter(events) { event ->
            navigateToDetail(event)
        }
        binding.rvEvents.apply {
            layoutManager = LinearLayoutManager(this@MainActivity)
            adapter = this@MainActivity.adapter
        }
    }

    private fun navigateToDetail(event: Event) {
        val intent = Intent(this, DetailActivity::class.java).apply {
            putExtra(DetailActivity.EXTRA_EVENT_ID, event.id)
        }
        startActivity(intent)
        overridePendingTransition(android.R.anim.slide_in_left, android.R.anim.slide_out_right)
    }

    private fun animateHeader() {
        binding.headerCard.alpha = 0f
        binding.headerCard.translationY = -50f
        binding.headerCard.animate()
            .alpha(1f)
            .translationY(0f)
            .setDuration(400)
            .start()
    }
}
