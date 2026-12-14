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

    //Pruebas de bajada
    @Test
    fun `Pulsar nivel_0 desde nivel 1 inicia la bajada`() {
        nivel_actual = Niveles.NIVEL_1.valor
        pulsar_boton(Botones.nivel_0)

        assertEquals(2, gestor())
        assertEquals(Estados.MovingDOWN, estado_acual)
    }

    @Test
    fun `MovingDOWN permanece en movimiento si no ha llegado`() {
        estado_acual = Estados.MovingDOWN

        assertEquals(2, gestor())
        assertEquals(Estados.MovingDOWN, estado_acual)
    }

    @Test
    fun `MovingDOWN llega al nivel 0 cuando se registra la llegada`() {
        nivel_actual = Niveles.MOVIENDO.valor
        estado_acual = Estados.MovingDOWN

        registrar_llegada()

        assertEquals(0, gestor())
        assertEquals(Estados.Idle, estado_acual)
    }

    //Pruebas de la botonera
    @Test
    fun `Pulsar el boton del nivel actual no provoca movimiento`() {
        pulsar_boton(Botones.nivel_0)

        assertEquals(0, gestor())
        assertEquals(Estados.Idle, estado_acual)
    }

    @Test
    fun `El boton pulsado se consume al procesarlo`() {
        pulsar_boton(Botones.nivel_1)

        gestor()

        assertEquals(Botones.ninguno, boton)
    }

    @Test
    fun `Pulsar nivel_1 desde nivel 1 no provoca movimiento`() {
        nivel_actual = Niveles.NIVEL_1.valor
        pulsar_boton(Botones.nivel_1)

        assertEquals(1, gestor())
        assertEquals(Estados.Idle, estado_acual)
    }

    //Pruebas de error
    @Test
    fun `Un fallo lleva a Error desde Idle`() {
        activar_fallo()

        assertEquals(-1, gestor())
        assertEquals(Estados.Error, estado_acual)
    }

    @Test
    fun `Un fallo lleva a Error desde MovingUP`() {
        estado_acual = Estados.MovingUP

        activar_fallo()

        assertEquals(-1, gestor())
        assertEquals(Estados.Error, estado_acual)
    }

    @Test
    fun `Un fallo lleva a Error desde MovingDOWN`() {
        estado_acual = Estados.MovingDOWN

        activar_fallo()

        assertEquals(-1, gestor())
        assertEquals(Estados.Error, estado_acual)
    }

    @Test
    fun `Error permanece en Error`() {
        estado_acual = Estados.Error

        gestor()

        assertEquals(Estados.Error, estado_acual)
        assertEquals(-1, nivel_actual)
    }
}