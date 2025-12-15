package but.info.s101.membre2

import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.Test

class TestToken {
    @Test
    fun testCompterTokens() {
        assertEquals(compterTokens(""),0)
        assertEquals(compterTokens(" "),0)
        assertEquals(compterTokens("."),0)
        assertEquals(compterTokens("kayak est un étudiant brillant"),5)
        assertEquals(compterTokens("Crois-tu que ton mot de passe \$iutinfo est sécurisé ? LOL ! "),10)
        assertEquals(compterTokens("L’éléphant mange des pommes-de-terre ! Qu’est-ce qu’il aime ? Il n’aime pas… les carottes."),16)
    }
}
