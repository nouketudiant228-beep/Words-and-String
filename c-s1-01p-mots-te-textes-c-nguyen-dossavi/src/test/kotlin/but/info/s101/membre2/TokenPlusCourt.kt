package but.info.s101.membre2

import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows
import kotlin.test.assertEquals

class TokenPlusCourt {
    @Test
    fun `test cas nominal retourne le token le plus court dans le texte de référence`() {
        // Given
        val texte = "L’éléphant mange des pommes-de-terre ! Qu’est-ce qu’il aime ? Il n’aime pas... les carottes."

        // When
        val resultat = tokenLePlusCourt(texte)

        // Then
        assertEquals("n", resultat)
    }

    @Test
    fun `test un seul token retourne ce token`() {
        // Given
        val texte = "Hello"

        // When
        val resultat = tokenLePlusCourt(texte)

        // Then
        assertEquals("Hello", resultat)
    }

    @Test
    fun `test avec nombres retourne le nombre le plus court`() {
        // Given
        val texte = "Code 123 Test 4567 X"

        // When
        val resultat = tokenLePlusCourt(texte)

        // Then
        assertEquals("X", resultat)
    }

    @Test
    fun `test texte vide lance exception`() {
        // Given
        val texte = ""

        // When & Then
        assertThrows<IllegalArgumentException> {
            tokenLePlusCourt(texte)
        }
    }

    @Test
    fun `test texte avec espaces seulement lance exception`() {
        // Given
        val texte = "     "

        // When & Then
        assertThrows<IllegalArgumentException> {
            tokenLePlusCourt(texte)
        }
    }

}