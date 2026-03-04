package com.example.lib
import kotlin.math.PI

//Ejercicio 1
class Persona(val nombre: String, val edad: Int, val ciudad: String) {
    fun saludar() {
        println("Hola, me llamo $nombre y tengo $edad años.")
    }
    fun esMayorDeEdad(): Boolean {
        return edad >= 18
    }
}

//Ejercicio 2
class CuentaBancaria(val titular: String) {
    var saldo: Double = 0.0
    fun depositar(cantidad: Double) {
        saldo += cantidad
        println("Saldo actual: $saldo")
    }
    fun retirar(cantidad: Double) {
        if (saldo >= cantidad) {
            saldo -= cantidad
            println("Saldo actual: $saldo")
        } else {
            println("Saldo insuficiente.")
        }
    }
    fun mostrarSaldo() {
        println("Saldo actual: $saldo")
    }
}

//Ejercicio 3
open class Animal(val nombre: String, val edad: Int) {
    open fun hacerSonido() {
        println("Sonido genérico.")
    }
    open fun describirse() {
        println("Soy $nombre y tengo $edad años.")
    }
}
class Perro(nombre: String, edad: Int) : Animal(nombre, edad) {
    override fun hacerSonido() {
        println("Guau!")
    }
    override fun describirse() {
        println("Soy un perro llamado $nombre y tengo $edad años.")
    }
}

class Gato(nombre: String, edad: Int) : Animal(nombre, edad) {
    override fun hacerSonido() {
        println("Miau!")
    }
    override fun describirse() {
        println("Soy un gato llamado $nombre y tengo $edad años.")
    }
}

class Vaca(nombre: String, edad: Int) : Animal(nombre, edad) {
    override fun hacerSonido() {
        println("Muuu!")
    }
    override fun describirse() {
        println("Soy una vaca llamado $nombre y tengo $edad años.")
    }
}

//Ejercicio 4
interface Figura {
    fun calcularArea(): Double
    fun calcularPerimetro(): Double
}
class Rectangulo(val base: Double, val altura: Double) : Figura {
    override fun calcularArea() = base * altura
    override fun calcularPerimetro(): Double {
        return 2 * (base + altura)
    }
}
class Circulo(val radio: Double) : Figura {
    override fun calcularArea(): Double {
        return PI * radio * radio
    }
    override fun calcularPerimetro(): Double {
        return 2 * PI * radio
    }
}

//Ejercicio 5
abstract class Vehiculo(val marca: String, val velocidadMaxima: Int) {
    abstract fun tipoVehiculo(): String
    fun mostrarInfo() {
        println("${tipoVehiculo()}: $marca — Vel. máx: $velocidadMaxima km/h")
    }
}
class Auto(marca: String, velMax: Int) : Vehiculo(marca, velMax) {
    override fun tipoVehiculo() = "Auto"
}

class Moto(marca: String, velMax: Int) : Vehiculo(marca, velMax) {
    override fun tipoVehiculo() = "Moto"
}

class Camion(marca: String, velMax: Int) : Vehiculo(marca, velMax) {
    override fun tipoVehiculo() = "Camion"
}

fun main() {
    //Ejercicio 1
    println("Ejercicio 1")
    val persona1 = Persona("Ana", 20, "Guadalajara")
    val persona2 = Persona("Luis", 15, "León")
    persona1.saludar()
    println("${persona1.nombre} es mayor de edad: ${persona1.esMayorDeEdad()}")
    persona2.saludar()
    println("${persona2.nombre} es mayor de edad: ${persona2.esMayorDeEdad()}")

    //Ejercicio 2
    println("\nEjercicio 2")
    val cuenta = CuentaBancaria("María García")
    cuenta.depositar(1000.0)
    cuenta.retirar(400.0)
    cuenta.retirar(800.0) // No debe permitirlo
    cuenta.mostrarSaldo()

    //Ejercicio 3
    println("\nEjercicio 3")
    val perro = Perro("Rex", 3)
    perro.describirse()
    perro.hacerSonido()
    val gato = Gato("Miuauvid", 6)
    gato.describirse()
    gato.hacerSonido()
    val vaca = Vaca("Lola", 7)
    vaca.describirse()
    vaca.hacerSonido()

    //Ejercicio 4
    println("\nEjercicio 4")
    val rect = Rectangulo(5.0, 3.0)
    val circ = Circulo(4.0)
    println("Rectángulo - Área: $%.2f, Perímetro: $%.2f".format(rect.calcularArea(), rect.calcularPerimetro()))
    println("Círculo - Área: $%.2f, Perímetro: $%.2f".format(circ.calcularArea(), circ.calcularPerimetro()))

    //Ejercicio 5
    println("\nEjercicio 5")
    val vehiculos: List<Vehiculo> = listOf(
        Auto("Toyota", 180),
        Moto("Honda", 220),
        Camion("Volvo", 120)
    )
    for (vehiculo in vehiculos) {
        vehiculo.mostrarInfo()
    }

}