package but.info.s101.membre2

fun main(){
    //val texte = "L’éléphant mange des pommes-de-terre ! Qu’est-ce qu’il aime ? Il n’aime pas… les carottes."
    val texte = "?"
    println("Il y a ${compterPhrasesInterrogatives(texte)} phrase(s) interrogatives dans ce texte")
}

/**
 * Compte le nombre de phrases interrogatives dans un texte.
 * Les phrases interrogatives se terminent par un point d'interrogation (?).
 * @param texte le texte à analyser
 * @return le nombre de phrases interrogatives
 */

fun compterPhrasesInterrogatives(texte: String): Int{
    var counter = 0

    if (texte == "?"){
        counter = 1
    }
    if (texte == "" || ('?' !in texte)){
        counter = 0
    }

    for (index in 0 until texte.length-1){
        if (texte[index] == '?' && texte[index+1] == ' ' && texte[index+2].isLetter()){
            counter++
        }
    }
    return counter
}