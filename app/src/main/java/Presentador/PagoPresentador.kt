package Presentador

import Contrato.ContratoPago
import Modelo.Estudiante


class PagoPresentador(private var vista: ContratoPago.Vista?) : ContratoPago.Presentador

{
    override fun calcularPago(estudiante: Estudiante) {
        val montoOrg = 1000.0
        val montoFinal = when {
            estudiante.promedio >= 9.5 -> montoOrg * 0.6
            estudiante.promedio >= 8.5 -> montoOrg * 0.8
            else -> montoOrg
        }

        vista?.mostrarResultado(
            estudiante.nombre,
            estudiante.carrera,
            estudiante.promedio.toString(),
            String.format("$%.2f", montoFinal)
        )
    }

}