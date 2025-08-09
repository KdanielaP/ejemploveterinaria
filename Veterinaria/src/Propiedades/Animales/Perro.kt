package Propiedades.Animales

import Propiedades.Mascota

class Perro(
    nombre: String,
    fechaNac: String,
    numeroIdentificacion: String,
    raza: String
) : Mascota(nombre, fechaNac, numeroIdentificacion, raza) {

    override fun bañar() {
        println("Bañando al perro $nombre")
    }

    override fun cepillar() {
        println("Cepillando al perro $nombre")
    }

    fun pasear() {
        println("El perro $nombre está paseando")
    }
}
