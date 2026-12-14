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

    // Pruebas de subida
    @Test
    fun `Pulsar nivel_1 desde nivel 0 inicia la subida`() {
        pulsar_boton(Botones.nivel_1)

        assertEquals(2, gestor())
        assertEquals(Estados.MovingUP, estado_acual)
    }

    @Test
    fun `MovingUP permanece en movimiento si no ha llegado`() {
        estado_acual = Estados.MovingUP

        assertEquals(2, gestor())
        assertEquals(Estados.MovingUP, estado_acual)
    }

    @Test
    fun `MovingUP llega al nivel 1 cuando se registra la llegada`() {
        estado_acual = Estados.MovingUP

        registrar_llegada()

        assertEquals(1, gestor())
        assertEquals(Estados.Idle, estado_acual)
    }

    @Test
    fun `La llegada se consume despues de subir`() {
        estado_acual = Estados.MovingUP

        registrar_llegada()
        gestor()

        assertFalse(llegada)
    }
}