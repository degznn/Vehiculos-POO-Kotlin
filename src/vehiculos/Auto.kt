package vehiculos

class Auto(
    marca: String,
    modelo: String,
    velocidadMaxima: Int = 180,
    var numeroPuertas: Int = 4
) : Vehiculo(marca, modelo, velocidadMaxima), Conducible {

    override val tipo = "Auto"

    constructor(marca: String, modelo: String) : this(marca, modelo, 220, 2)

    override fun acelerar() {
        println("$marca $modelo acelera suavemente hasta $velocidadMaxima km/h")
    }

    override fun frenar() {
        println("$marca $modelo frena con el sistema de frenos ABS")
    }
}