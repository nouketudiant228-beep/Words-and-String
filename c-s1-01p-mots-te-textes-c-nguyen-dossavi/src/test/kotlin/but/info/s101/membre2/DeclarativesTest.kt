package but.info.s101.membre2

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test

class DeclarativesTest {
    @Test
    fun testDeclaratives(){
        assertEquals(0,compterPhrasesDeclaratives(""))
        assertEquals(1,compterPhrasesDeclaratives("."))
        assertEquals(0,compterPhrasesDeclaratives(" ?"))
        assertEquals(1,compterPhrasesDeclaratives("..."))
        assertEquals(0,compterPhrasesDeclaratives("kayak est un étudiant brillant"))
        assertEquals(1,compterPhrasesDeclaratives("L’éléphant mange des pommes-de-terre ! Qu’est-ce qu’il aime ? Il n’aime pas… les carottes."))
    }
}
