package Contrato
import Modelo.Estudiante

class ContratoIns {

    interface Vista {

            fun mostrarError(mensaje: String)
            fun irAPago(estudiante: Estudiante)
        }

        interface Presentador {
            fun envDatos(nombre: String, matricula: String, carrera: String, promedio: String)
        }
}