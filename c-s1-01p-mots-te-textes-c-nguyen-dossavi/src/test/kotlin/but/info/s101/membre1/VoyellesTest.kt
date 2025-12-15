package but.info.s101.membre1

import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.Test

class VoyellesTest {
    @Test
    fun testContientVoyelleTrue() {
        assertTrue(contientVoyelle("kayak", 'a'))
        assertTrue(contientVoyelle("image", 'a'))
        assertTrue(contientVoyelle("Image", 'i'))
        assertTrue(contientVoyelle("manger", 'a'))
    }

    @Test
    fun testContientVoyelleFalse() {
        assertFalse(contientVoyelle("kayak", 'e'))
        assertFalse(contientVoyelle("image", 'o'))
        assertFalse(contientVoyelle("Image", 'u'))
    }

    @Test
    fun testCompteVoyellesDansMotsAvecVoyelles() {
        assertEquals(2, compteVoyelles("Kill Bill"))
        assertEquals(6, compteVoyelles("Le nom de la rose"))
    }

}