package but.info.s101.membre2

import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows
import kotlin.test.assertEquals

class MoyenneTokenTest {
    @Test
    fun `test cas nominal avec tokens de longueurs variees (texte de référence)`() {
        // Given
        val texte = "L’éléphant mange des pommes-de-terre ! Qu’est-ce qu’il aime ? Il n’aime pas... les carottes."

        // When
        val resultat = longueurMoyenneTokens(texte)

        // Then
        assertEquals(4.3125, resultat, 0.0001)
    }

    @Test
    fun `test un seul token`() {
        // Given
        val texte = "Bonjour"

        // When
        val resultat = longueurMoyenneTokens(texte)

        // Then
        assertEquals(7.0, resultat, 0.0001)
    }

    @Test
    fun `test texte vide lance exception`() {
        // Given
        val texte = ""

        // When & Then
        assertThrows<IllegalArgumentException> {
            longueurMoyenneTokens(texte)
        }
    }

    @Test
    fun `test texte avec espaces seulement`() {
        // Given
        val texte = "     "
        // Si recupererTokens retourne un tableau vide, exception attendue

        // When & Then
        assertThrows<IllegalArgumentException> {
            longueurMoyenneTokens(texte)
        }
    }

    @Test
    fun `test avec nombres et caractères spéciaux`() {
        // Given
        val texte = "Code 123 Test 456 # & ^,;:;,feeghjr [|è 'é-"

        // When
        val resultat = longueurMoyenneTokens(texte)

        // Then
        assertEquals(3.571, resultat, 0.001)
    }
}