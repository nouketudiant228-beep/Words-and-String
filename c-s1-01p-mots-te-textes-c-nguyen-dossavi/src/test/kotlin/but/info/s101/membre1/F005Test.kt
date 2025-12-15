package but.info.s101.membre1

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test

class F005Test {
    @Test
    fun testNombreDePhrasesExclamatives() {
        assertEquals(compterPhrasesExclamatives("L’éléphant mange des pommes-de-terre !"), 1)
        // Test avec texte de référence
        assertEquals(compterPhrasesExclamatives("L’éléphant mange des pommes-de-terre ! Phrase2 ! Phrase3!"), 3)
        // Test avec texte avec plusieures phrases
    }
}