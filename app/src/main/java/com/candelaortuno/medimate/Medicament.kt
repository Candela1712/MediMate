package com.candelaortuno.medimate

data class Medicament(
    val id: Int,
    val nom: String,
    val motiu: String,
    val aHoresFixes: Boolean,
    val maxim: String,
    val notes: String
)