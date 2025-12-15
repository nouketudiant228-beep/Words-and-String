package but.info.s101.membre2

import kotlin.code

fun main() {
    val texte = "L’éléphant mange des pommes-de-terre ! Qu’est-ce qu’il aime ? Il n’aime pas… les carottes."
    println("Texte : $texte")
    println("Nombre de Tokens : ${compterTokens(texte)}")
}

/**
 * Compte le nombre total de tokens dans un texte.
 * Un token est une unité lexicale (mot).
 * @param texte le texte à analyser
 * @return le nombre de tokens
 */

fun compterTokens(texte: String): Int {
    var count = 0
    var dansUnToken = false
    var iterant = 0

    while(iterant < texte.length) {
        val caractere = texte[iterant]

        if (accepteCaractere(caractere)) {
            if (!dansUnToken) {
                count++
                dansUnToken = true

            }
        } else {
            if (interditCaractere(caractere)) {
                dansUnToken = false
            } else {
                dansUnToken = false
            }
        }
        iterant++
    }
    return count
}


fun interditCaractere(caractere: Char): Boolean {
    return (caractere == '\'' || caractere == '\"')
}


fun accepteCaractere(caractere : Char) : Boolean {
    var sortie : Boolean = false
    if (
            (caractere.code in 48..57) ||
            (caractere.code in 65..90) ||
            (caractere.code in 97..122) ||
            (caractere.code in 192..255) ||
            (caractere == '-')
            ) {
        sortie = true
    }
    return sortie
}