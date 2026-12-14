package org.danielcastelao.dam

var nivel_actual: Int = Niveles.NIVEL_0.valor
var estado_acual: Estados = Estados.Idle
var boton: Botones = Botones.ninguno
var fallo: Boolean = false
var llegada: Boolean = false

//Funciones para modificar las variables
fun pulsar_boton(boton_pulsado: Botones) {
    boton = boton_pulsado
}

fun activar_fallo() {
    fallo = true
}

fun registrar_llegada() {
    llegada = true
}

fun reiniciar_maquina() {
    nivel_actual = Niveles.NIVEL_0.valor
    estado_acual = Estados.Idle
    boton = Botones.ninguno
    fallo = false
    llegada = false
}

//FUncion principal del gestor
fun gestor(): Int {

    estado_acual = if (fallo) {

        Estados.Error

    } else {

        when (estado_acual) {

            is Estados.Idle -> {
                Estados.Idle.procesar()
            }

            is Estados.MovingUP -> {
                Estados.MovingUP.procesar()
            }

            is Estados.MovingDOWN -> {
                Estados.MovingDOWN.procesar()
            }

            is Estados.Error -> {
                Estados.Error.procesar()
            }
        }
    }

    estado_acual.onEnter()

    return nivel_actual
}
