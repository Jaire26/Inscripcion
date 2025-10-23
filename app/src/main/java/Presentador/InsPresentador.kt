package Presentador

import Contrato.ContratoIns
import Modelo.Estudiante

class InsPresentador (private val vista: ContratoIns.Vista) : ContratoIns.Presentador {
    override fun envDatos(nombre: String, matricula: String, carrera: String, promedio: String)
    {
        if (nombre.isEmpty() || matricula.isEmpty() || carrera.isEmpty() || promedio.isEmpty()) {
            vista.mostrarError("Todos los campos son obligatorios")
            return
        }

        val prom = promedio.toDoubleOrNull()
        if (prom == null || prom < 0 || prom > 10) {
            vista.mostrarError("Promedio no válido (0-10)")
            return
        }
        val estudiante = Estudiante(nombre, matricula, carrera, prom)
        vista.irAPago(estudiante)
    }
}