package but.info.s101.membre1

fun longueurMoyennePhrases(texte: String): Double {
    var compteurTokens = 0
    var compteurPhrases = 0
    var token = false
    var i = 0
    while (i < texte.length) {
        val c = texte[i]
        val separateur = (c == ' ' || c == '\t' || c == '\n' || c == '’')
        val ponctuation = (c == ',' || c == '!' || c == '?' || c == ':' || c == '.' || c == ';')
        val pointsSuspension = (c == '.' && i + 2 < texte.length && texte[i + 1] == '.' && texte[i + 2] == '.') || c == '…'
        val finPhrase = (c == '.' || c == '!' || c == '?' || c == '…')
        if (separateur || ponctuation || pointsSuspension) {
            token = false
            if (finPhrase) {
                compteurPhrases++
            }
            i += if (pointsSuspension) {
                if (c == '…') 1 else 3
            } else 1
        } else {
            if (!token) {
                compteurTokens++
                token = true
            }
            i++
        }
    }
    if (compteurPhrases == 0) compteurPhrases = 1
    return compteurTokens.toDouble() / compteurPhrases
}
