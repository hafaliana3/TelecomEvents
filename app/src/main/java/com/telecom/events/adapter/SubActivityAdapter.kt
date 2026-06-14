package com.telecom.events.adapter

import android.graphics.Color
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.telecom.events.databinding.ItemSubActivityBinding
import com.telecom.events.model.SubActivity

class SubActivityAdapter(
    private val subActivities: MutableList<SubActivity>,
    private val accentColor: String,
    private val onRegisterClick: (SubActivity, Int) -> Unit
) : RecyclerView.Adapter<SubActivityAdapter.SubActivityViewHolder>() {

    inner class SubActivityViewHolder(val binding: ItemSubActivityBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): SubActivityViewHolder {
        val binding = ItemSubActivityBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return SubActivityViewHolder(binding)
    }

    override fun onBindViewHolder(holder: SubActivityViewHolder, position: Int) {
        val sub = subActivities[position]
        val color = Color.parseColor(accentColor)

        with(holder.binding) {
            tvSubTitle.text = sub.title
            tvSubDescription.text = sub.description
            tvSubDate.text = "📅 ${sub.date}"
            tvSubTime.text = "⏰ ${sub.time}"
            tvSubLocation.text = "📍 ${sub.location}"
            tvSubNumber.text = "${position + 1}"
            tvSubNumber.setTextColor(color)
            tvSubNumber.background.setTint(Color.argb(30, Color.red(color), Color.green(color), Color.blue(color)))
            dividerAccent.setBackgroundColor(color)

            updateButtonState(this, sub, color)

            btnRegister.setOnClickListener {
                sub.isRegistered = !sub.isRegistered
                updateButtonState(this, sub, color)
                onRegisterClick(sub, position)
            }

            root.alpha = 0f
            root.animate().alpha(1f).setDuration(250).setStartDelay((position * 100).toLong()).start()
        }
    }

    private fun updateButtonState(binding: ItemSubActivityBinding, sub: SubActivity, color: Int) {
        if (sub.isRegistered) {
            binding.btnRegister.text = "✓ Inscrit"
            binding.btnRegister.setBackgroundColor(color)
            binding.btnRegister.setTextColor(Color.WHITE)
        } else {
            binding.btnRegister.text = "S'inscrire"
            binding.btnRegister.setBackgroundColor(Color.WHITE)
            binding.btnRegister.setTextColor(color)
        }
    }

    override fun getItemCount() = subActivities.size
}
