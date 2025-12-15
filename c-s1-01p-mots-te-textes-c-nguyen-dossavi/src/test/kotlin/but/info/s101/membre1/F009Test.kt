package but.info.s101.membre1

import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.Test

class F009Test {
    @Test
    fun TestlongueurMoyennePhrases() {
        var texte = ""
        texte = "L’éléphant mange des pommes-de-terre ! Qu’est-ce qu’il aime ? Il n’aime pas… les carottes"
        assertEquals(5.333333333333333, longueurMoyennePhrases(texte))
    }
    @Test
    fun testLongueurMoyennePhrasesSansPonctuation() {
        var texte = "Ceci est une phrase sans ponctuation"
        assertEquals(6.0, longueurMoyennePhrases(texte))
    }
    @Test
    fun testLongueurMoyennePhrasesTexteVide() {
        var texte = ""
        assertEquals(0.0, longueurMoyennePhrases(texte))
    }
}
