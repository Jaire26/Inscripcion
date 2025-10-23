package Contrato
import Modelo.Estudiante

interface ContratoPago {

    interface Vista {
        fun mostrarResultado(nombre: String, carrera: String, promedio: String, pago: String)
    }

    interface Presentador {
        fun calcularPago(estudiante: Estudiante)
    }
}





