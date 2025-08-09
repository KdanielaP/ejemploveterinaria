import Propiedades.Animales.Gato
import Propiedades.Animales.Perro
import Propiedades.Personal.Cuidador
import Propiedades.Personal.ServicioExtra
import Propiedades.Propietario
import Propiedades.Reservacion

fun main() {
    // Crear propietario
    val propietario = Propietario(
        nombre = "Ana López",
        telefono = "5555-1234",
        direccion = "Calle Las Rosas 45",
        nit = "456789-K"
    )

    // Crear mascotas
    val gato = Gato(
        nombre = "Michi",
        fechaNac = "2022-06-15",
        numeroIdentificacion = "G123",
        raza = "Siames"
    )

    val perro = Perro(
        nombre = "Rocky",
        fechaNac = "2021-03-20",
        numeroIdentificacion = "P456",
        raza = "Labrador"
    )

    // El propietario deja las mascotas
    propietario.dejarMascota(gato)
    propietario.dejarMascota(perro)

    // Acciones con mascotas
    gato.jugar()
    perro.pasear()
    gato.bañar()
    perro.cepillar()

    // Crear cuidador
    val cuidador = Cuidador()
    cuidador.cuidarMascota(gato)
    cuidador.cuidarMascota(perro)

    // Crear una reservación
    val reservacion = Reservacion(
        fechaIngreso = "2025-08-05",
        fechaEgreso = "2025-08-10",
        numero = 1,
        costo = 500.0,
        noHabitacion = 101
    )

    // Agregar mascotas a la reservación
    reservacion.agendar(gato)
    reservacion.agendar(perro)

    // Crear servicio extra
    val bañoExtra = ServicioExtra(
        nombre = "Baño especial",
        descripcion = "Baño con productos dermatológicos",
        precio = 50.0
    )

    // Agregar servicio extra a la reservación
    reservacion.agregarExtra(bañoExtra)

    // Finalizar y pagar reservación
    reservacion.finalizar()
    propietario.pagar(reservacion)
}
