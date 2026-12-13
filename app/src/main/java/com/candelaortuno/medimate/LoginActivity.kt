package com.candelaortuno.medimate

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.widget.doAfterTextChanged
import com.candelaortuno.medimate.databinding.ActivityLoginBinding
import com.google.android.material.textfield.TextInputLayout

class LoginActivity : AppCompatActivity() {

    private lateinit var binding: ActivityLoginBinding
    private val viewModel: LoginViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityLoginBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(binding.loginRoot) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        viewModel.errorEmail.observe(this) { error ->
            mostrarError(binding.tilEmail, error)
        }
        viewModel.errorPassword.observe(this) { error ->
            mostrarError(binding.tilPassword, error)
        }
        viewModel.loginCorrecte.observe(this) { correcte ->
            if (correcte) {
                viewModel.resultatConsumit()
                obrirPrincipal()
            }
        }

        binding.etEmail.doAfterTextChanged { text ->
            viewModel.validarEmail(text.toString())
        }
        binding.etPassword.doAfterTextChanged { text ->
            viewModel.validarPassword(text.toString())
        }

        binding.btnLogin.setOnClickListener {
            viewModel.validar(
                binding.etEmail.text.toString(),
                binding.etPassword.text.toString()
            )
        }
        binding.btnContinueWithoutAccount.setOnClickListener { obrirPrincipal() }
        binding.tvGoToRegister.setOnClickListener {
            startActivity(Intent(this, RegisterActivity::class.java))
        }
    }

    private fun obrirPrincipal() {
        startActivity(Intent(this, MainActivity::class.java))
        finish()
    }

    private fun mostrarError(camp: TextInputLayout, error: Int?) {
        if (error == null) {
            camp.error = null
        } else {
            camp.error = getString(error)
        }
    }
}