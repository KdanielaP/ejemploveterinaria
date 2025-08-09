package Propiedades.Animales

import Propiedades.Mascota

class Gato(
    nombre: String,
    fechaNac: String,
    numeroIdentificacion: String,
    raza: String
) : Mascota(nombre, fechaNac, numeroIdentificacion, raza) {

    override fun bañar() {
        println("Bañando al gato $nombre")
    }

    override fun cepillar() {
        println("Cepillando al gato $nombre")
    }

    fun jugar() {
        println("El gato $nombre está jugando")
    }
}
