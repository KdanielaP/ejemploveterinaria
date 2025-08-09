package Propiedades

class Propietario(
    private val nombre: String,
    private val telefono: String,
    private val direccion: String,
    private val nit: String
) {
    private val mascotas = mutableListOf<Mascota>()

    fun dejarMascota(mascota: Mascota) {
        mascotas.add(mascota)
    }

    fun pagar(reservacion: Reservacion) {
        println("Pagando reservación con número ${reservacion.numero}")
    }
}
