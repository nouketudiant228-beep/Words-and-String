package but.info.s101.membre1

/**
* Récupère les tokens d'un texte dans un tableau.
*
* @param texte Le texte dont on veut récupérer les tokens
* @return le tableau contenant les tokens
*/
fun recupererTokens(texte: String): Array<String> {
    var compteur = 0
    var token = false
    var i = 0

    while (i < texte.length) {
        val c = texte[i]
        val separateur = (c == ' ' || c == '\t' || c == '\n' || c == '’')
        val ponctuation = (c == ',' || c == '!' || c == '?' || c == ':' || c == '.' || c == ';')
        val pointsSuspension = (c == '.' && i + 2 < texte.length && texte[i + 1] == '.' && texte[i + 2] == '.'
                || c == '…')

        if (separateur || ponctuation || pointsSuspension) {
            token = false
            i += if (pointsSuspension) if (c == '…') 1 else 3 else 1
        } else {
            if (!token) {
                compteur++
                token = true
            }
            i++
        }
    }
    val tokens = Array(compteur) { "" }
    var index = 0
    val tokenChars = CharArray(texte.length)
    var tokenLength = 0
    i = 0

    while (i < texte.length) {
        val c = texte[i]
        val separateur = (c == ' ' || c == '\t' || c == '\n' || c == '’')
        val ponctuation = (c == ',' || c == '!' || c == '?' || c == ':' || c == '.' || c == ';')
        val pointsSuspension = (c == '.' && i + 2 < texte.length && texte[i + 1] == '.' && texte[i + 2] == '.'
                || c == '…')

        if (separateur || ponctuation || pointsSuspension) {
            if (tokenLength > 0) {
                tokens[index++] = String(tokenChars, 0, tokenLength)
                tokenLength = 0
            }
            i += if (pointsSuspension) if (c == '…') 1 else 3 else 1
        } else {
            tokenChars[tokenLength++] = c
            i++
        }
    }

    if (tokenLength > 0) {
        tokens[index] = String(tokenChars, 0, tokenLength)
    }

    return tokens
}
