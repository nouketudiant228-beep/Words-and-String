package but.info.s101.membre2

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.Test

class InterrogativesTest {
    @Test
    fun testInterrogatives(){
        assertEquals(0,compterPhrasesInterrogatives(""))
        assertEquals(1,compterPhrasesInterrogatives("?"))
        assertEquals(0,compterPhrasesInterrogatives(" !"))
        assertEquals(1,compterPhrasesInterrogatives("..."))
        assertEquals(0,compterPhrasesInterrogatives("kayak est un étudiant brillant"))
        assertEquals(1,compterPhrasesInterrogatives("L’éléphant mange des pommes-de-terre ! Qu’est-ce qu’il aime ? Il n’aime pas… les carottes."))
    }
}
