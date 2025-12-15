package but.info.s101.membre2

import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows
import kotlin.test.assertEquals


class TokenPlusLongTest {

    @Test
    fun `Test avec cas Nominal avec une phrase complète (texte de référence)`(){
        // Given
        val texte = "L’éléphant mange des pommes-de-terre ! Qu’est-ce qu’il aime ? Il n’aime pas... les carottes."

        // When
        var resultat = tokenLePlusLong(texte)

        // Then
        assertEquals("pommes-de-terre",resultat)
    }

    @Test
    fun `test egalite retourne le premier token`() {
        // Given
        val texte = "chat velo pain"

        // When
        val resultat = tokenLePlusLong(texte)

        // Then
        assertEquals("chat", resultat)
    }

    @Test
    fun `test un seul token dans le texte`() {
        // Given
        val texte = "Eventuel"

        // When
        val resultat = tokenLePlusLong(texte)

        // Then
        assertEquals("Eventuel", resultat)
    }

    @Test
    fun `test texte vide lance exception`() {
        // Given
        val texte = ""

        // When & Then
        assertThrows<IllegalArgumentException> {
            tokenLePlusLong(texte)
        }
    }

    @Test
    fun `test texte avec espaces seulement lance exception`() {
        // Given
        val texte = "     "

        // When & Then
        assertThrows<IllegalArgumentException> {
            tokenLePlusLong(texte)
        }
    }

    @Test
    fun `test avec nombres et symboles`() {
        // Given
        val texte = "Code123456 Test OK"
        // Tokens : ["Code123456", "Test", "OK"]
        // Le plus long : "Code123456" (10 caractères)

        // When
        val resultat = tokenLePlusLong(texte)

        // Then
        assertEquals("Code123456", resultat)
    }

    @Test
    fun `test token le plus long en fin`() {
        // Given
        val texte = "le de ordinateur"

        // When
        val resultat = tokenLePlusLong(texte)

        // Then
        assertEquals("ordinateur", resultat)
    }

}