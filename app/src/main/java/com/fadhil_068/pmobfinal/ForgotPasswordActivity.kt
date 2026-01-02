package com.fadhil_068.pmobfinal

import android.os.Bundle
import android.util.Patterns
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.fadhil_068.pmobfinal.databinding.ActivityForgotPasswordBinding
import com.google.firebase.auth.FirebaseAuth

class ForgotPasswordActivity : AppCompatActivity() {

    private lateinit var binding: ActivityForgotPasswordBinding
    private val auth = FirebaseAuth.getInstance()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityForgotPasswordBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.ivBack.setOnClickListener {
            finish()
        }

        binding.btnSend.setOnClickListener {
            val email = binding.edtEmail.text.toString().trim()

            if (email.isEmpty()) {
                Toast.makeText(this, "Masukkan alamat email terlebih dahulu", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
                Toast.makeText(this, "Format email tidak valid", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            binding.btnSend.isEnabled = false
            binding.btnSend.text = "Mengirim..."

            auth.sendPasswordResetEmail(email)
                .addOnSuccessListener {
                    Toast.makeText(
                        this,
                        "Link reset password telah dikirim ke $email",
                        Toast.LENGTH_LONG
                    ).show()
                    finish()
                }
                .addOnFailureListener { exception ->
                    val errorMessage = when (exception) {
                        is com.google.firebase.auth.FirebaseAuthInvalidUserException ->
                            "Email tidak terdaftar di sistem kami"
                        else ->
                            exception.message ?: "Gagal mengirim link reset"
                    }
                    Toast.makeText(this, errorMessage, Toast.LENGTH_LONG).show()

                    binding.btnSend.isEnabled = true
                    binding.btnSend.text = "Kirim Link Reset"
                }
        }
    }
}