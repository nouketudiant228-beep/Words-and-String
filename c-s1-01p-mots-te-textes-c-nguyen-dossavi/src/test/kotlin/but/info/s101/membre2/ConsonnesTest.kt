package but.info.s101.membre2

import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.Test

class ConsonnesTest {
    @Test
    fun testContientConsonneTrue() {
        assertTrue(contientConsonne("kayak", 'k'))
        assertTrue(contientConsonne("image", 'm'))
        assertTrue(contientConsonne("ImaGe", 'g'))
    }

    @Test
    fun testContientConsonneFalse() {
        assertFalse(contientConsonne("kayak", 'm'))
        assertFalse(contientConsonne("image", 'k'))
        assertFalse(contientConsonne("Image", 'd'))
    }

    @Test
    fun testCompteConsonnesDansMotsAvecConsonnes() {
        assertEquals(6, compteConsonnes("Kill Bill"))
        assertEquals(7, compteConsonnes("Le nom de la rose"))
        assertEquals(4, compteConsonnes("Salut les fraudes !"))
    }

}


