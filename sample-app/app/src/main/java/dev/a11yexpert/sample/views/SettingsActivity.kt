package dev.a11yexpert.sample.views

import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.view.View
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import dev.a11yexpert.sample.databinding.ActivitySettingsBinding
import dev.a11yexpert.sample.databinding.ItemThemeOptionBinding

class SettingsActivity : AppCompatActivity() {

    private val handler = Handler(Looper.getMainLooper())
    private val themes = listOf("System default", "Light", "Dark")
    private var selectedTheme = 0
    private val themeRows = mutableListOf<ItemThemeOptionBinding>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val binding = ActivitySettingsBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.switchOrders.setOnCheckedChangeListener { _, checked ->
            Toast.makeText(this, if (checked) "On" else "Off", Toast.LENGTH_SHORT).show()
        }

        themes.forEachIndexed { index, name ->
            val row = ItemThemeOptionBinding.inflate(layoutInflater, binding.themeOptions, true)
            row.label.text = name
            row.label.setOnClickListener {
                selectedTheme = index
                renderThemes()
            }
            themeRows += row
        }
        renderThemes()

        binding.clearCache.setOnClickListener {
            binding.confirmOverlay.visibility = View.VISIBLE
        }
        binding.confirmCancel.setOnClickListener {
            binding.confirmOverlay.visibility = View.GONE
        }
        binding.confirmOk.setOnClickListener {
            binding.confirmOverlay.visibility = View.GONE
            binding.progress.visibility = View.VISIBLE
            handler.postDelayed({
                binding.progress.visibility = View.GONE
                binding.banner.visibility = View.VISIBLE
                handler.postDelayed({ binding.banner.visibility = View.GONE }, 2000)
            }, 1500)
        }
    }

    private fun renderThemes() {
        themeRows.forEachIndexed { index, row ->
            row.check.visibility = if (index == selectedTheme) View.VISIBLE else View.INVISIBLE
        }
    }

    override fun onDestroy() {
        handler.removeCallbacksAndMessages(null)
        super.onDestroy()
    }
}
