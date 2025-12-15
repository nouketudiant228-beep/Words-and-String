package but.info.s101.membre1

import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.Test

class F003Test {
    @Test
    fun testNombreDePhrases() {
        assertEquals(compterPhrases("L’éléphant mange des pommes-de-terre ! Qu’est-ce qu’il aime ? Il n’aime pas… les carottes."),3)
        // Test avec texte de référence
        assertEquals(compterPhrases("Phrase1! Phrase2! Phrase3? Phrase4? Phrase5!"),5)
        // Test avec texte seulement avec des ! ou ?
    }
}