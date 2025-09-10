package com.example.stressrelesee

import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.stressrelesee.databinding.ActivityJurnalBinding
import com.google.android.material.chip.Chip
import com.google.firebase.database.FirebaseDatabase

class JurnalActivity : AppCompatActivity() {

    private lateinit var binding: ActivityJurnalBinding
    private val database = FirebaseDatabase.getInstance().getReference("jurnals")

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityJurnalBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.toolbar.setNavigationOnClickListener {
            finish()
        }

        binding.btnSimpanJurnal.setOnClickListener {
            saveJurnal()
        }
    }

    private fun saveJurnal() {
        val selectedChipId = binding.chipGroupFeeling.checkedChipId
        if (selectedChipId == View.NO_ID) {
            Toast.makeText(this, "Silakan pilih perasaanmu", Toast.LENGTH_SHORT).show()
            return
        }
        val selectedChip: Chip = findViewById(selectedChipId)
        val feeling = selectedChip.text.toString()

        val message = binding.tilJurnalMessage.editText?.text.toString().trim()
        if (message.isEmpty()) {
            Toast.makeText(this, "Pesan tidak boleh kosong", Toast.LENGTH_SHORT).show()
            return
        }

        val jurnalId = database.push().key ?: return
        val timestamp = System.currentTimeMillis()
        val jurnal = Jurnal(jurnalId, feeling, message, timestamp)

        database.child(jurnalId).setValue(jurnal).addOnCompleteListener { task ->
            if (task.isSuccessful) {
                Toast.makeText(this, "Jurnal berhasil disimpan", Toast.LENGTH_SHORT).show()
                finish()
            } else {
                Toast.makeText(this, "Gagal menyimpan: ${task.exception?.message}", Toast.LENGTH_LONG).show()
            }
        }
    }
}