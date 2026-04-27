package com.gomez.feacture.Captcha


 // Deje esta parte aqui por que en el viewmodel no puede ir la data class
data class CaptchaAnimal(
    val id: Int,
    val name: String,
    val imageRes: Int,
    val isSelected: Boolean = false
)
