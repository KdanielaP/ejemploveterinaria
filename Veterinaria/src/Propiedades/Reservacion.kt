package Propiedades

import Propiedades.Personal.ServicioExtra

class Reservacion(
    val fechaIngreso: String,
    val fechaEgreso: String,
    val numero: Int,
    val costo: Double,
    val noHabitacion: Int
) {
    private val mascotas = mutableListOf<Mascota>()
    private val serviciosExtra = mutableListOf<ServicioExtra>()

    fun agendar(mascota: Mascota) {
        mascotas.add(mascota)
    }

    fun agregarExtra(extra: ServicioExtra) {
        serviciosExtra.add(extra)
    }

    fun cancelar() {
        println("Reservación #$numero cancelada")
    }

    fun finalizar() {
        println("Reservación #$numero finalizada")
    }
}
