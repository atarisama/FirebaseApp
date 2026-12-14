package com.example.firebaseappu3

data class Persona(
    var uid: String = "",
    var nombre: String = "",
    var apellidos: String = "",
    var correo: String = "",
    var password: String = "",
) {
    override fun toString(): String {
        return "$nombre $apellidos"
    }
}