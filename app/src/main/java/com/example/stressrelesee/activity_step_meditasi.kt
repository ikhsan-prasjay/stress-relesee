package com.example.stressrelesee

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.stressrelesee.databinding.ActivityStepMeditasiBinding

class StepMeditasiActivity : AppCompatActivity() {

    private lateinit var binding: ActivityStepMeditasiBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityStepMeditasiBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.toolbar.setNavigationOnClickListener {
            finish()
        }
    }
}