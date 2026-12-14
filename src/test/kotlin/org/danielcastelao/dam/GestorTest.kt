package org.danielcastelao.dam

import kotlin.test.AfterTest
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertTrue

class GestorTest {

    @AfterTest
    fun restaurarEstado() {
        reiniciar_maquina()
    }

    //Pruebas de los estados
    @Test
    fun `Idle establece el nivel 0 al inicio`() {
        estado_acual = Estados.Idle

        assertEquals(0, gestor())
        assertEquals(Estados.Idle, estado_acual)
    }

    @Test
    fun `MovingUP establece el nivel 2`() {
        estado_acual = Estados.MovingUP

        assertEquals(2, gestor())
        assertEquals(2, nivel_actual)
    }

    @Test
    fun `MovingDOWN establece el nivel 2`() {
        estado_acual = Estados.MovingDOWN

        assertEquals(2, gestor())
        assertEquals(2, nivel_actual)
    }

    @Test
    fun `Error establece el nivel -1`() {
        estado_acual = Estados.Error

        assertEquals(-1, gestor())
        assertEquals(-1, nivel_actual)
    }
}