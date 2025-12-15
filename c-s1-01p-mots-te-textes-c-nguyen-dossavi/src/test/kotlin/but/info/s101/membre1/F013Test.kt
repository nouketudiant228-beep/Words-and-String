package but.info.s101.membre1

import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.Test

class F013Test {
    @Test
    fun testRatioFormeToken() {
        val texte = "L’éléphant mange des pommes-de-terre ! Qu’est-ce qu’il aime ? Il n’aime pas… les carottes."
        val resultat = ratioFormeToken(texte)
        val attendu = 0.8125
        assertEquals(attendu, resultat)
    }

    @Test
    fun testTexteVide() {
        val texte = ""
        val resultat = ratioFormeToken(texte)
        val attendu = 0.0
        assertEquals(attendu, resultat)
    }

    @Test
    fun testRepetitionMots() {
        val texte = "Chat chat chat chat."
        val resultat = ratioFormeToken(texte)
        val attendu = 0.25
        assertEquals(attendu, resultat)
    }
}
