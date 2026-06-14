package com.telecom.events.adapter

import android.graphics.Color
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.telecom.events.databinding.ItemEventBinding
import com.telecom.events.model.Event

class EventAdapter(
    private val events: List<Event>,
    private val onEventClick: (Event) -> Unit
) : RecyclerView.Adapter<EventAdapter.EventViewHolder>() {

    inner class EventViewHolder(val binding: ItemEventBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): EventViewHolder {
        val binding = ItemEventBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return EventViewHolder(binding)
    }

    override fun onBindViewHolder(holder: EventViewHolder, position: Int) {
        val event = events[position]
        with(holder.binding) {
            tvEmoji.text = event.emoji
            tvEventTitle.text = event.title
            tvEventSubtitle.text = event.subtitle
            tvEventDate.text = event.dateRange
            tvActivityCount.text = "${event.subActivities.size} activités"
            tvEventDescription.text = event.description

            val color = Color.parseColor(event.colorHex)
            viewColorBar.setBackgroundColor(color)
            tvActivityCount.setTextColor(color)

            root.setOnClickListener { onEventClick(event) }

            // Animate on bind
            root.alpha = 0f
            root.animate().alpha(1f).setDuration(300).setStartDelay((position * 80).toLong()).start()
        }
    }

    override fun getItemCount() = events.size
}
