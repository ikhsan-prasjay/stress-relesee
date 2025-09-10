package com.example.stressrelesee

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.stressrelesee.databinding.ActivityItemJurnalBinding
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class JurnalAdapter(private val jurnalList: List<Jurnal>) : RecyclerView.Adapter<JurnalAdapter.JurnalViewHolder>() {

    // Menggunakan ViewBinding untuk item
    inner class JurnalViewHolder(val binding: ActivityItemJurnalBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): JurnalViewHolder {
        val binding = ActivityItemJurnalBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return JurnalViewHolder(binding)
    }

    override fun getItemCount() = jurnalList.size

    override fun onBindViewHolder(holder: JurnalViewHolder, position: Int) {
        val jurnal = jurnalList[position]
        holder.binding.apply {
            tvFeeling.text = jurnal.feeling
            tvMessage.text = jurnal.message

            // Mengatur ikon berdasarkan perasaan
            val feelingIcon = when (jurnal.feeling) {
                "Senang" -> R.drawable.ic_mood
                "Sedih" -> R.drawable.ic_sentiment_very_dissatisfied
                "Biasa" -> R.drawable.ic_sentiment_neutral
                "Marah" -> R.drawable.ic_sentiment_extremely_dissatisfied
                else -> R.drawable.ic_sentiment_neutral
            }
            ivFeelingIcon.setImageResource(feelingIcon)

            // Format timestamp menjadi tanggal yang mudah dibaca
            jurnal.timestamp?.let {
                val sdf = SimpleDateFormat("dd MMM yyyy, HH:mm", Locale.getDefault())
                tvTimestamp.text = sdf.format(Date(it))
            }
        }
    }
}