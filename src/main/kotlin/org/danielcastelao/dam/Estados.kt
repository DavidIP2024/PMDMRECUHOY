package org.danielcastelao.dam

// Posibles niveles del mecanismo.
enum class Niveles(val valor: Int) {
    NIVEL_0(0),
    NIVEL_1(1),
    MOVIENDO(2),
    ERROR(-1)
}

// Botones de la botonera interior.
enum class Botones {
    nivel_0,
    nivel_1,
    ninguno
}

// Posibles estados de la máquina.
sealed class Estados {
    abstract fun onEnter()
    abstract fun procesar(): Estados


    // Estado IDLE
    object Idle : Estados() {

        override fun onEnter() {
            if (nivel_actual != Niveles.NIVEL_0.valor &&
                nivel_actual != Niveles.NIVEL_1.valor
            ) {
                nivel_actual = Niveles.NIVEL_0.valor
            }
        }

        fun leerBoton(): Botones {
            val pulsado = boton
            boton = Botones.ninguno
            return pulsado
        }

        fun decidirMovimiento(pulsado: Botones): Estados {
            return when {
                pulsado == Botones.nivel_1 &&
                        nivel_actual == Niveles.NIVEL_0.valor -> {
                    Estados.MovingUP
                }

                pulsado == Botones.nivel_0 &&
                        nivel_actual == Niveles.NIVEL_1.valor -> {
                    Estados.MovingDOWN
                }

                else -> {
                    Estados.Idle
                }
            }
        }

        override fun procesar(): Estados {
            val pulsado = leerBoton()
            return decidirMovimiento(pulsado)
        }
    }

    // Estado MOVINGUP
    object MovingUP : Estados() {

        override fun onEnter() {
            nivel_actual = Niveles.MOVIENDO.valor
        }

        fun comprobarLlegada(): Estados {
            return if (llegada) {
                llegada = false
                nivel_actual = Niveles.NIVEL_1.valor
                Estados.Idle
            } else {
                Estados.MovingUP
            }
        }

        override fun procesar(): Estados {
            return comprobarLlegada()
        }
    }

    //Estado MOVINGDOWN
    object MovingDOWN : Estados() {

        override fun onEnter() {
            nivel_actual = Niveles.MOVIENDO.valor
        }

        fun comprobarLlegada(): Estados {
            return if (llegada) {
                llegada = false
                nivel_actual = Niveles.NIVEL_0.valor
                Estados.Idle
            } else {
                Estados.MovingDOWN
            }
        }

        override fun procesar(): Estados {
            return comprobarLlegada()
        }
    }

    //Estado ERROR
    object Error : Estados() {

        override fun onEnter() {
            nivel_actual = Niveles.ERROR.valor
        }

        fun mantenerError(): Estados {
            return Estados.Error
        }

        override fun procesar(): Estados {
            return mantenerError()
        }
    }
}
