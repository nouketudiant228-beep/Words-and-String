package but.info.s101.membre2

import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows

class FormesDistinctesTest {
    @Test
    fun `test texte vide retourne zero`() {
        // Given
        val texte = ""

        assertThrows<IllegalArgumentException> {
            compterFormes(texte)
        }
    }

    @Test
    fun `test cas nominal avec texte de référence`() {
        // Given
        val texte = "L’éléphant mange des pommes-de-terre ! Qu’est-ce qu’il aime ? Il n’aime pas... les carottes."

        // When
        val resultat = compterFormes(texte)

        // Then
        assertEquals(13, resultat)
    }

    @Test
    fun `test tous les tokens identiques meme casse`() {
        // Given
        val texte = "chat chat chat chat"

        // When
        val resultat = compterFormes(texte)

        // Then
        assertEquals(1, resultat)
    }

    @Test
    fun `test un seul token`() {
        // Given
        val texte = "Bonjour"

        // When
        val resultat = compterFormes(texte)

        // Then
        assertEquals(1, resultat)
    }

    @Test
    fun `test avec nombres repetes`() {
        // Given
        val texte = "123 abc 123 ABC 456"

        // When
        val resultat = compterFormes(texte)

        // Then
        assertEquals(3, resultat)
    }

    @Test
    fun `test avec de l'espace vide`() {
        // Given
        val texte = "    "


        // Then
        assertThrows<IllegalArgumentException> {
            compterFormes(texte)
        }
    }

}


