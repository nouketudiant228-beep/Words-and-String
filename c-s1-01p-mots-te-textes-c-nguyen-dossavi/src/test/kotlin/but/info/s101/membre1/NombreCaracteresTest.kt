package but.info.s101.membre1

import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.Test

class NombreCaracteresTest {
    @Test
    fun testNombreCaracteresAvecEspaces() {
        assertEquals(90,compterCaracteres("L’éléphant mange des pommes-de-terre ! Qu’est-ce qu’il aime ? Il n’aime pas… les carottes.",true))
    }
    @Test
    fun testNombreCaracteresSansEspaces() {
        assertEquals(77,compterCaracteres("L’éléphantmangedespommes-de-terre!Qu’est-cequ’ilaime?Iln’aimepas…les carottes.", false))
    }
}