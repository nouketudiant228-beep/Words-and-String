package but.info.s101.membre1

/**
 * Compte le nombre de phrases exclamatives dans un texte.
 * Les phrases exclamatives se terminent par un point d'exclamation (!).
 * @param texte le texte à analyser
 * @return le nombre de phrases exclamatives
 */
fun compterPhrasesExclamatives(texte: String): Int {
    var compteur = 0
    for (phrase in texte) {
        if (phrase == '!') {
            compteur++
        }
    }
    return compteur
    }