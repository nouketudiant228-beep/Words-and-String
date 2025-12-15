package but.info.s101.membre2

import but.info.s101.membre1.recupererTokens

fun main(){
    val texte = "L’éléphant mange des pommes-de-terre ! Qu’est-ce qu’il aime ? Il n’aime pas... les carottes."
    println(tokenLePlusLong(texte))
}
/**
 * Retourne le token le plus long du texte.
 * En cas d'égalité, retourne le premier trouvé.
 * @param texte le texte à analyser
 * @return le token ayant le plus de caractères
 */
fun tokenLePlusLong(texte: String): String {
    require(texte.isNotBlank() && texte.length > 0)

    val tableau = recupererTokens(texte)
    var maxToken = ""
    try {
        var maxLength = 0
        for (index in tableau.indices) {
            if (tableau[index].length > maxLength){
                maxLength = tableau[index].length
                maxToken = tableau[index]
            }
        }
    } catch (iae: IllegalArgumentException){
        println(iae.message)
    }
    return maxToken
}

