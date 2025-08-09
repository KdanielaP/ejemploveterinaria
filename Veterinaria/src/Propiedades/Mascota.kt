package Propiedades
abstract class Mascota(
    protected val nombre: String,
    protected val fechaNac: String,
    protected val numeroIdentificacion: String,
    protected val raza: String
) {
    abstract fun bañar()
    abstract fun cepillar()
}
