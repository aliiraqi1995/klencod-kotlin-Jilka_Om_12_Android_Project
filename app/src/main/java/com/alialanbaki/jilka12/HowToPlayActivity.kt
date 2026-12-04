package com.alialanbaki.jilka12

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.alialanbaki.jilka12.databinding.ActivityHowToPlayBinding

class HowToPlayActivity : AppCompatActivity() {

    private lateinit var binding: ActivityHowToPlayBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityHowToPlayBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.tvRulesBody.text = """$rules_text""".trimIndent()

        binding.btnBackFromRules.setOnClickListener {
            finish()
        }
    }
}
