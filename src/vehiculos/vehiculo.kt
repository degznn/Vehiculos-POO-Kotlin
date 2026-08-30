package vehiculos

abstract class Vehiculo(
    var marca: String,
    var modelo: String,
    var velocidadMaxima: Int = 120
) {

    abstract val tipo: String

    init {
        println("Registrando vehículo: $marca $modelo")
    }

    val descripcion: String
        get() = "$marca $modelo ($tipo) - Vel. máx: $velocidadMaxima km/h"

    open fun arrancar() {
        println("$marca $modelo está arrancando...")
    }
}