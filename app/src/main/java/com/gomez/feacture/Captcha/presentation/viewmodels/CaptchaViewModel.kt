package com.gomez.feacture.Captcha.presentation.viewmodels

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.gomez.feacture.Captcha.CaptchaAnimal
import com.gomez.Captcha.R

class CaptchaViewModel : ViewModel() {

    private val allAnimals = listOf(
        CaptchaAnimal(1, "Búho", R.drawable.buho),
        CaptchaAnimal(2, "Gato", R.drawable.gato),
        CaptchaAnimal(3, "León", R.drawable.leon),
        CaptchaAnimal(4, "Cebra", R.drawable.cebra),
        CaptchaAnimal(5, "Ratón", R.drawable.raton),
        CaptchaAnimal(6, "Zorro", R.drawable.zorro),
        CaptchaAnimal(7, "Caballo", R.drawable.caballo),
        CaptchaAnimal(8, "Colibrí", R.drawable.colibri),
        CaptchaAnimal(9, "Pantera", R.drawable.pantera),
        CaptchaAnimal(10, "Rinoceronte", R.drawable.rino)
    )

    val currentCaptchaImages = mutableStateListOf<CaptchaAnimal>()
    
    var targetAnimal by mutableStateOf<CaptchaAnimal?>(null)
        private set

    var resultMessage by mutableStateOf("")
        private set

    init {
        generateNewCaptcha()
    }

    fun generateNewCaptcha() {
        resultMessage = ""
        currentCaptchaImages.clear()
        
        val randomSelection = allAnimals.shuffled().take(4)
        currentCaptchaImages.addAll(randomSelection)
        
        targetAnimal = randomSelection.random()
    }

    fun toggleSelection(animal: CaptchaAnimal) {
        val index = currentCaptchaImages.indexOf(animal)
        if (index != -1) {
            for (i in currentCaptchaImages.indices) {
                currentCaptchaImages[i] = currentCaptchaImages[i].copy(
                    isSelected = (i == index && !animal.isSelected)
                )
            }
        }
    }

    fun verify() {
        val selectedItem = currentCaptchaImages.find { it.isSelected }
        
        if (selectedItem == null) {
            resultMessage = "Por favor, selecciona una imagen"
            return
        }

        if (selectedItem.id == targetAnimal?.id) {
            resultMessage = "¡Correcto! Eres un humano."
        } else {
            resultMessage = "Incorrecto. Inténtalo de nuevo."
        }
    }
}
