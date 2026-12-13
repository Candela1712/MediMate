package com.candelaortuno.medimate

object Validador {

    fun comprovarNom(nom: String): Int? {
        val netejat = nom.trim()
        if (netejat.isEmpty()) return R.string.error_nom_buit
        if (netejat.length < 2) return R.string.error_nom_curt
        if (!netejat.all { it.isLetter() || it == ' ' }) return R.string.error_nom_invalid
        return null
    }

    fun comprovarEmail(email: String): Int? {
        if (email.isBlank()) return R.string.error_email_buit
        val arroba = email.indexOf("@")
        val punt = email.lastIndexOf(".")
        val caractersValids = email.all { it.isLetterOrDigit() || it in "._-+@" }
        val unaArroba = email.count { it == '@' } == 1
        if (!caractersValids || !unaArroba || arroba < 1) return R.string.error_email_invalid
        if (email.contains("..") || punt < arroba + 2 || email.length - punt - 1 < 2) {
            return R.string.error_email_invalid
        }
        return null
    }

    fun comprovarPassword(password: String): Int? {
        if (password.isEmpty()) return R.string.error_password_buit
        if (password.length < 8) return R.string.error_password_curta
        if (password.none { it.isDigit() }) return R.string.error_password_sense_numero
        if (password.none { it.isLetter() }) return R.string.error_password_sense_lletra
        return null
    }

    fun comprovarNomMedicament(nom: String): Int? {
        if (nom.isBlank()) return R.string.error_med_nom_buit
        return null
    }

    fun comprovarMotiu(motiu: String): Int? {
        if (motiu.isBlank()) return R.string.error_motiu_buit
        return null
    }
}