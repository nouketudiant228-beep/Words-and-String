package but.info.s101.membre2

import but.info.s101.membre1.recupererTokens

// Une fonction qui répertorie les tokens dans un tableau ou une chaine de caractère donnée

// Pour chacun de ces tokens répertoriés, fais la somme de leurs tailles puis divise par le nombre de tokens

fun main(){
    val texte = "Code 123 Test 456 # & ^,;:;,feeghjr"
    println(texte)
    println(longueurMoyenneTokens(texte))
}

/**
 * Calcule la longueur moyenne des tokens en nombre de caractères.
 * @param texte le texte à analyser
 * @return la longueur moyenne des tokens en caractères
 */

fun longueurMoyenneTokens(texte: String): Double{
    require(texte.length > 0 && texte.isNotBlank()) {"Vous ne pouvez entrer du texte vide !"}

    var result : Double = 0.0

    try {
        val tableau = recupererTokens(texte)
        var somme = 0.0
        for (indice in tableau.indices){
            val token = tableau[indice]
            somme += token.length
        }
        result = somme / tableau.size

    } catch (e: IllegalArgumentException){
        println(e.message)
    }

    return result
}
