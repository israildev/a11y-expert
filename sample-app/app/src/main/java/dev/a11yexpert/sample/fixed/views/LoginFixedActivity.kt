package dev.a11yexpert.sample.fixed.views

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import dev.a11yexpert.sample.R
import dev.a11yexpert.sample.databinding.ActivityLoginFixedBinding

class LoginFixedActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val binding = ActivityLoginFixedBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setAccessibilityHeading(binding.title, true)
        binding.back.setOnClickListener { finish() }

        binding.forgot.setOnClickListener {
            Toast.makeText(this, R.string.fx_reset_sent, Toast.LENGTH_SHORT).show()
        }

        binding.login.setOnClickListener {
            val phoneOk = (binding.phone.text?.length ?: 0) >= 9
            val passwordOk = (binding.password.text?.length ?: 0) >= 8
            // TextInputLayout shows the error under its own field and announces it.
            binding.phoneLayout.error = if (phoneOk) null else getString(R.string.fx_phone_error)
            binding.passwordLayout.error = if (passwordOk) null else getString(R.string.fx_password_error)
            when {
                !phoneOk -> binding.phone.requestFocus()
                !passwordOk -> binding.password.requestFocus()
                else -> Toast.makeText(this, R.string.fx_logged_in, Toast.LENGTH_SHORT).show()
            }
        }
    }
}
