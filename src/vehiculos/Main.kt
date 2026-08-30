package vehiculos

fun crearVehiculos() {

    val auto1 = Auto("Toyota", "Corolla")

    println(auto1.descripcion)
    auto1.arrancar()
    auto1.acelerar()
    auto1.frenar()

    println()

    val autoDeportivo = Auto("Ferrari", "F8")

    println(autoDeportivo.descripcion)
    autoDeportivo.arrancar()
    autoDeportivo.acelerar()
    autoDeportivo.frenar()

    println()

    val moto1 = Moto("Yamaha", "MT-07", cilindrada = 700)

    println(moto1.descripcion)
    moto1.arrancar()
    moto1.acelerar()
    moto1.frenar()
}

fun main() {
    crearVehiculos()
}