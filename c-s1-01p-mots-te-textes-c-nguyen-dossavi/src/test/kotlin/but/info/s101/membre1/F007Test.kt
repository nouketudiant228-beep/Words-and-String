package but.info.s101.membre1

import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.Test

class F007Test {
    @Test
    fun testRecuperTokens() {
        assertArrayEquals(
            arrayOf(
                "L",
                "éléphant",
                "mange",
                "des",
                "pommes-de-terre",
                "Qu",
                "est-ce",
                "qu",
                "il",
                "aime",
                "Il",
                "n",
                "aime",
                "pas",
                "les",
                "carottes"
            ),
            recupererTokens("L’éléphant mange des pommes-de-terre ! Qu’est-ce qu’il aime ? Il n’aime pas… les carottes.")
        )
    }

    @Test
    fun testRecupererTokensSansPonctuation() {
        assertArrayEquals(
            arrayOf("Bonjour", "le", "monde"), recupererTokens("Bonjour le monde")
        )
    }

    @Test
    fun testRecupererTokensAvecEspaces() {
        assertArrayEquals(
            arrayOf("Bonjour", "à", "tous"), recupererTokens("Bonjour   à   tous")
        )
    }

    @Test
    fun testRecupererTokensAvecApostrophe() {
        assertArrayEquals(
            arrayOf("C", "est", "l", "heure"),
            recupererTokens("C’est l’heure")
        )
    }

    @Test
    fun testRecupererTokensAvecTirets() {
        assertArrayEquals(
            arrayOf("mot-clé", "avec", "tirets"),
            recupererTokens("mot-clé avec tirets")
        )
    }
}

