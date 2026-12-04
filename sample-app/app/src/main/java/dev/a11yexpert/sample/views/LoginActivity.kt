package dev.a11yexpert.sample.views

import android.os.Bundle
import android.text.InputType
import android.view.View
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import dev.a11yexpert.sample.databinding.ActivityLoginBinding

class LoginActivity : AppCompatActivity() {

    private var passwordVisible = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val binding = ActivityLoginBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.togglePassword.setOnClickListener {
            passwordVisible = !passwordVisible
            binding.password.inputType = if (passwordVisible) {
                InputType.TYPE_CLASS_TEXT or InputType.TYPE_TEXT_VARIATION_VISIBLE_PASSWORD
            } else {
                InputType.TYPE_CLASS_TEXT or InputType.TYPE_TEXT_VARIATION_PASSWORD
            }
            binding.password.setSelection(binding.password.text.length)
        }

        binding.forgot.setOnClickListener {
            Toast.makeText(this, "Reset link sent", Toast.LENGTH_SHORT).show()
        }

        binding.login.setOnClickListener {
            val phoneOk = binding.phone.text.length >= 9
            val passwordOk = binding.password.text.length >= 8
            if (phoneOk && passwordOk) {
                binding.error.visibility = View.GONE
                Toast.makeText(this, "Logged in", Toast.LENGTH_SHORT).show()
            } else {
                binding.error.text = "Error"
                binding.error.visibility = View.VISIBLE
                binding.root.announceForAccessibility("Error")
            }
        }
    }
}
