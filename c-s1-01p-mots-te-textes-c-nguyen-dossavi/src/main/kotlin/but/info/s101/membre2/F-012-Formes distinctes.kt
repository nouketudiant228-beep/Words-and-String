
import but.info.s101.membre1.recupererTokens

fun main(){
    val texte = "L’éléphant mange des pommes-de-terre ! Qu’est-ce qu’il aime ? Il n’aime pas... les carottes."
    println(compterFormes(texte))
}

fun compterFormes(texte: String): Int {
    require(texte.isNotEmpty()) {"Le texte ne peut être vide !"}
    require(texte.isNotBlank()) {"Le texte ne peut être un espace vide !"}

    var tableau = recupererTokens(texte)
    var indice = 0

    try {
        for (iterant in 0 until tableau.size) {

            val selfTokens: String = tableau[iterant].lowercase()
            tableau[iterant].lowercase()
            var estIdentique= false

            for (i in (iterant+1) ..< tableau.size) {

                val compareToken = tableau[i].lowercase()
                if (selfTokens == compareToken) {
                    estIdentique = true
                }
            }

            if (!estIdentique) {
                indice++
            }
        }
    } catch (e: Exception) {
        println("e.message")
    }
    return indice
}