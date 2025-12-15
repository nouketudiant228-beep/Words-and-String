package but.info.s101.membre2

/**
 * Indique si un texte contient au moins une consonne donnée.
 *
 * @param texte le texte à analyser
 * @param consonne la voyelle à rechercher dans le texte
 * @return true si le texte contient la voyelle, false sinon
 */
fun main(){
    val mot = "abartarz"
    println(contientConsonne(mot, 'r'))
    println(compteConsonnes("r"))
}

fun contientConsonne(texte: String, consonne: Char): Boolean {
    return texte.contains(consonne, true)
}

/**
 * Compte le nombre total de consonnes dans un texte.
 *
 * @param texte le texte à analyser
 * @return le nombre de voyelles
 */
fun compteConsonnes(texte: String): Int {
    var i = 0
    var compteurConsonnes = 0
    while (i < texte.length) {
        when (texte[i].lowercaseChar()) {
            'a', 'e', 'i', 'o', 'u', 'y', ' ', '\n' -> {}
            else -> compteurConsonnes++
        }
        i++
    }
    return compteurConsonnes
}