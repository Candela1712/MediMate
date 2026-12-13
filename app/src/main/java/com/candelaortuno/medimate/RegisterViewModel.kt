package com.candelaortuno.medimate

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel

class RegisterViewModel : ViewModel() {

    private val _errorNom = MutableLiveData<Int?>()
    val errorNom: LiveData<Int?> = _errorNom

    private val _errorEmail = MutableLiveData<Int?>()
    val errorEmail: LiveData<Int?> = _errorEmail

    private val _errorPassword = MutableLiveData<Int?>()
    val errorPassword: LiveData<Int?> = _errorPassword

    private val _registreCorrecte = MutableLiveData<Boolean>()
    val registreCorrecte: LiveData<Boolean> = _registreCorrecte

    fun validarNom(nom: String) {
        _errorNom.value = Validador.comprovarNom(nom)
    }

    fun validarEmail(email: String) {
        _errorEmail.value = Validador.comprovarEmail(email)
    }

    fun validarPassword(password: String) {
        _errorPassword.value = Validador.comprovarPassword(password)
    }

    fun validar(nom: String, email: String, password: String) {
        val resultatNom = Validador.comprovarNom(nom)
        val resultatEmail = Validador.comprovarEmail(email)
        val resultatPassword = Validador.comprovarPassword(password)
        _errorNom.value = resultatNom
        _errorEmail.value = resultatEmail
        _errorPassword.value = resultatPassword
        _registreCorrecte.value =
            resultatNom == null && resultatEmail == null && resultatPassword == null
    }

    fun resultatConsumit() {
        _registreCorrecte.value = false
    }
}