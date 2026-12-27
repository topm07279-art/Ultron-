package com.seuprojeto.assistente.security

import java.text.Normalizer

object EmergencyPhraseGuard {
    private const val TRIGGER = "autodestruicao codigo pao de queijo"

    fun normalize(input: String): String =
        Normalizer.normalize(input.lowercase().trim(), Normalizer.Form.NFD)
            .replace("\\p{Mn}+".toRegex(), "")
            .replace("\\s+".toRegex(), " ")

    fun matchesTrigger(text: String): Boolean =
        normalize(text).contains(TRIGGER)
}
