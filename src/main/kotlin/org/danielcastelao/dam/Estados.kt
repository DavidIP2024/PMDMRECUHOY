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
}
