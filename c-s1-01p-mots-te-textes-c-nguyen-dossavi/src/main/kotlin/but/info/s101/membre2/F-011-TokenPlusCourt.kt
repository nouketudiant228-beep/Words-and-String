package but.info.s101.membre2

import but.info.s101.membre1.recupererTokens

fun main(){
    val texte = "L’éléphant mange des pommes-de-terre ! Qu’est-ce qu’il aime ? Il n’aime pas... les carottes."
    println(tokenLePlusCourt(texte))
}

/**
 * Retourne le token le plus court du texte (exclut la ponctuation).
 * En cas d'égalité, retourne le premier trouvé.
 * @param texte le texte à analyser
 * @return le token ayant le moins de caractères (hors ponctuation)
 */


fun tokenLePlusCourt(texte: String): String{
    require(texte.length > 0) {"Le texte doit contenir au moins un élément !"}
    require(texte.isNotBlank()) {"Le texte ne peut être un espace vide !"}

    val tableau = recupererTokens(texte)
    var minToken = tableau[0]

    try {
        var minLength = tableau[0].length
        for (index in tableau.indices) {
            if (tableau[index].length <= minLength){
                minLength = tableau[index].length
                minToken = tableau[index]
            }
        }
    } catch (iae: IllegalArgumentException) {
        println(iae.message)
    }

    return minToken
}