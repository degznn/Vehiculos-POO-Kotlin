package vehiculos

class Moto(
    marca: String,
    modelo: String,
    velocidadMaxima: Int = 150,
    var cilindrada: Int = 150
) : Vehiculo(marca, modelo, velocidadMaxima), Conducible {

    override val tipo = "Moto"

    override fun acelerar() {
        println("$marca $modelo acelera rápido, cilindrada: $cilindrada cc")
    }

    override fun frenar() {
        println("$marca $modelo frena con freno de disco delantero")
    }

    override fun arrancar() {
        println("$marca $modelo arranca con patada de encendido")
    }
}