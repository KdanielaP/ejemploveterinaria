package Propiedades.Personal

import Propiedades.Mascota

class Cuidador {
    private val mascotasACargo = mutableListOf<Mascota>()

    fun cuidarMascota(mascota: Mascota) {
        if (mascotasACargo.size < 4) {
            mascotasACargo.add(mascota)
        } else {
            println("Ya hay 4 mascotas bajo cuidado")
        }
    }
}
