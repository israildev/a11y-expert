package dev.a11ydoctor.sample.fixed.views

import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.SwitchCompat
import androidx.core.view.AccessibilityDelegateCompat
import androidx.core.view.ViewCompat
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat
import com.google.android.material.dialog.MaterialAlertDialogBuilder
import com.google.android.material.materialswitch.MaterialSwitch
import com.google.android.material.snackbar.Snackbar
import dev.a11ydoctor.sample.R
import dev.a11ydoctor.sample.databinding.ActivitySettingsFixedBinding

class SettingsFixedActivity : AppCompatActivity() {

    private val handler = Handler(Looper.getMainLooper())

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val binding = ActivitySettingsFixedBinding.inflate(layoutInflater)
        setContentView(binding.root)

        listOf(binding.title, binding.notificationsHeader, binding.themeHeader).forEach {
            ViewCompat.setAccessibilityHeading(it, true)
        }
        binding.back.setOnClickListener { finish() }

        binding.switchOrders.isChecked = true
        bindSwitchRow(binding.rowOrders, binding.switchOrders)
        bindSwitchRow(binding.rowPromo, binding.switchPromo)

        // A real dialog: its own window, focus moves into it, back closes it.
        binding.clearCache.setOnClickListener {
            MaterialAlertDialogBuilder(this)
                .setTitle(R.string.fx_clear_cache_title)
                .setMessage(R.string.fx_clear_cache_message)
                .setNegativeButton(R.string.fx_cancel, null)
                .setPositiveButton(R.string.fx_clear_cache) { _, _ -> clearCache(binding) }
                .show()
        }
    }

    /** "Order updates, Shipping and delivery status, switch, on". One stop, the row toggles. */
    private fun bindSwitchRow(row: View, switch: MaterialSwitch) {
        row.setOnClickListener { switch.isChecked = !switch.isChecked }
        ViewCompat.setAccessibilityDelegate(row, object : AccessibilityDelegateCompat() {
            override fun onInitializeAccessibilityNodeInfo(host: View, info: AccessibilityNodeInfoCompat) {
                super.onInitializeAccessibilityNodeInfo(host, info)
                info.className = SwitchCompat::class.java.name
                info.isCheckable = true
                info.isChecked = switch.isChecked
            }
        })
    }

    private fun clearCache(binding: ActivitySettingsFixedBinding) {
        binding.clearCache.isEnabled = false
        binding.progress.visibility = View.VISIBLE
        binding.status.setText(R.string.fx_clearing_cache) // live region: announced
        handler.postDelayed({
            binding.progress.visibility = View.GONE
            binding.status.text = ""
            binding.clearCache.isEnabled = true
            // Snackbar is announced and its duration follows the user's accessibility timeout.
            Snackbar.make(binding.root, R.string.fx_cache_cleared, Snackbar.LENGTH_LONG).show()
        }, 1500)
    }

    override fun onDestroy() {
        handler.removeCallbacksAndMessages(null)
        super.onDestroy()
    }
}
