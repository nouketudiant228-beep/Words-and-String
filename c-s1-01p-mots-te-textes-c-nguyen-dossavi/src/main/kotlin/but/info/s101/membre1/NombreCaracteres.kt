package but.info.s101.membre1

/**
 * Compte le nombre total de caractères dans un texte.
 * @param texte le texte à analyser
 * @param avecEspaces true pour inclure les espaces, false pour les exclure
 * @return le nombre de caractères
 */
fun compterCaracteres(texte: String, avecEspaces: Boolean): Int {
    var compteur = 0
    var i = 0

    while (i < texte.length) {
        val c = texte[i]
        if (avecEspaces || c != ' ') {
            compteur++
        }
        i++
    }

    return compteur

}