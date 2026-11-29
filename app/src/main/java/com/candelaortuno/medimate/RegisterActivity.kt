package com.candelaortuno.medimate

import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.ViewModelProvider
import com.candelaortuno.medimate.databinding.ActivityRegisterBinding
import com.google.android.material.textfield.TextInputLayout

class RegisterActivity : AppCompatActivity() {

    private lateinit var binding: ActivityRegisterBinding
    private lateinit var viewModel: RegisterViewModel

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityRegisterBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(binding.registerRoot) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        viewModel = ViewModelProvider(this).get(RegisterViewModel::class.java)

        viewModel.errorNom.observe(this) { error ->
            mostrarError(binding.tilName, error)
        }
        viewModel.errorEmail.observe(this) { error ->
            mostrarError(binding.tilRegisterEmail, error)
        }
        viewModel.errorPassword.observe(this) { error ->
            mostrarError(binding.tilRegisterPassword, error)
        }
        viewModel.registreCorrecte.observe(this) { correcte ->
            if (correcte) {
                Toast.makeText(this, R.string.register_ok, Toast.LENGTH_SHORT).show()
                finish()
            }
        }

        binding.btnRegister.setOnClickListener {
            viewModel.validar(
                binding.etName.text.toString(),
                binding.etRegisterEmail.text.toString(),
                binding.etRegisterPassword.text.toString()
            )
        }
        binding.btnBack.setOnClickListener { finish() }
        binding.tvGoToLogin.setOnClickListener { finish() }
    }

    private fun mostrarError(camp: TextInputLayout, error: Int?) {
        if (error == null) {
            camp.error = null
        } else {
            camp.error = getString(error)
        }
    }
}