package com.candelaortuno.medimate

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel

class LoginViewModel : ViewModel() {

    private val _errorEmail = MutableLiveData<Int?>()
    val errorEmail: LiveData<Int?> = _errorEmail

    private val _errorPassword = MutableLiveData<Int?>()
    val errorPassword: LiveData<Int?> = _errorPassword

    private val _loginCorrecte = MutableLiveData<Boolean>()
    val loginCorrecte: LiveData<Boolean> = _loginCorrecte

    fun validarEmail(email: String) {
        _errorEmail.value = Validador.comprovarEmail(email)
    }

    fun validarPassword(password: String) {
        _errorPassword.value = Validador.comprovarPassword(password)
    }

    fun validar(email: String, password: String) {
        val resultatEmail = Validador.comprovarEmail(email)
        val resultatPassword = Validador.comprovarPassword(password)
        _errorEmail.value = resultatEmail
        _errorPassword.value = resultatPassword
        _loginCorrecte.value = resultatEmail == null && resultatPassword == null
    }

    fun resultatConsumit() {
        _loginCorrecte.value = false
    }
}