package but.info.s101.membre1

/**
* Compte le nombre de phrases dans un texte.
* Les phrases sont délimitées par les signes : . ! ?
* @param texte le texte à analyser
* @return le nombre de phrases
*/

fun compterPhrases(texte: String): Int {
    var compteur = 0
    for (phrase in texte) {
        if (phrase == '.' || phrase == '!' || phrase == '?') {
            compteur++
        }
    }
    return compteur
}
