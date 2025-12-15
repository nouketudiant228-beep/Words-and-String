package but.info.s101.membre1

/**
 * Indique si un texte contient au moins une voyelle donnée.
 *
 * @param texte le texte à analyser
 * @param voyelle la voyelle à rechercher dans le texte
 * @return true si le texte contient la voyelle, false sinon
 */
fun contientVoyelle(texte: String, voyelle: Char): Boolean {
    return texte.contains(voyelle, true)
}

/**
 * Compte le nombre total de voyelles dans un texte.
 *
 * @param texte le texte à analyser
 * @return le nombre de voyelles
 */
fun compteVoyelles(texte: String): Int {
    var i = 0
    var compteurVoyelles = 0
    while (i < texte.length) {
        when (texte[i].lowercaseChar()) {
            'a', 'e', 'i', 'o', 'u', 'y' -> compteurVoyelles++
        }
        i++
    }
    return compteurVoyelles
}

