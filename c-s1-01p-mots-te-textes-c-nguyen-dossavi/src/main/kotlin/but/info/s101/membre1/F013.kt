package but.info.s101.membre1

/**
 * Calcule le ratio forme/token pour mesurer la richesse lexicale.
 * Plus le ratio est proche de 1, plus le vocabulaire est varié.
 * @param texte le texte à analyser
 * @return le ratio entre le nombre de formes et le nombre de tokens
 */
fun ratioFormeToken(texte: String): Double {
    var tokens = arrayOf<String>()
    var mot = ""
    var i = 0

    while (i < texte.length) {
        val c = texte[i]
        val separateur = (c == ' ' || c == '\t' || c == '\n' || c == '’')
        val ponctuation = (c == ',' || c == '!' || c == '?' || c == ':' || c == '.' || c == ';')
        val pointsSuspension =
            (c == '.' && i + 2 < texte.length && texte[i + 1] == '.' && texte[i + 2] == '.') || c == '…'

        if (separateur || ponctuation || pointsSuspension) {
            if (mot.isNotEmpty()) {
                tokens += mot
                mot = ""
            }
            i += if (pointsSuspension && c != '…') 3 else 1
        } else {
            mot += c
            i++
        }
    }

    if (mot.isNotEmpty()) {
        tokens += mot
    }

    if (tokens.isEmpty()) return 0.0

    var formesDistinctes = 0

    for (j in 0 until tokens.size) {
        val motCourant = tokens[j].lowercase()
        var vu = false
        var k = 0
        while (k < j) {
            val motCompare = tokens[k].lowercase()
            if (motCourant == motCompare) {
                vu = true
            }
            k++
        }
        if (!vu) {
            formesDistinctes++
        }
    }

    val nbTokens = tokens.size
    return formesDistinctes.toDouble() / nbTokens.toDouble()
}

