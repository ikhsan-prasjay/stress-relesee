package com.example.stressrelesee

import android.view.LayoutInflater
import android.view.ViewGroup
import android.widget.Toast
import androidx.recyclerview.widget.RecyclerView
import com.example.stressrelesee.databinding.ActivityItemEbookBinding
// import com.bumptech.glide.Glide // Uncomment jika ingin memuat gambar dari URL

class EbookAdapter(private val ebookList: List<Ebook>) : RecyclerView.Adapter<EbookAdapter.EbookViewHolder>() {

    inner class EbookViewHolder(val binding: ActivityItemEbookBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): EbookViewHolder {
        val binding = ActivityItemEbookBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return EbookViewHolder(binding)
    }

    override fun getItemCount() = ebookList.size

    override fun onBindViewHolder(holder: EbookViewHolder, position: Int) {
        val ebook = ebookList[position]
        holder.binding.apply {
            titleTextView.text = ebook.title
            authorTextView.text = ebook.author

            // Contoh memuat gambar dari URL menggunakan Glide (opsional)
            // Glide.with(holder.itemView.context)
            //     .load(ebook.coverImageUrl)
            //     .into(coverImageView)

            btnBaca.setOnClickListener {
                Toast.makeText(holder.itemView.context, "Membuka ${ebook.title}", Toast.LENGTH_SHORT).show()
            }
        }
    }
}