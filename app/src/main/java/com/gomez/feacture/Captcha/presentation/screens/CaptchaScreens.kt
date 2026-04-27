package com.gomez.feacture.Captcha.presentation.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.gomez.feacture.Captcha.CaptchaAnimal
import com.gomez.feacture.Captcha.presentation.viewmodels.CaptchaViewModel

@Composable
fun CaptchaScreen(
    viewModel: CaptchaViewModel = viewModel()
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "CAPTCHA DE SEGURIDAD",
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.primary
        )

        Spacer(modifier = Modifier.height(16.dp))

        viewModel.targetAnimal?.let { target ->
            Text(
                text = "Selecciona la imagen de: ${target.name}",
                fontSize = 18.sp,
                color = Color.DarkGray
            )
        }

        Spacer(modifier = Modifier.height(24.dp))

        // Matriz 2x2
        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            modifier = Modifier
                .size(300.dp),
            contentPadding = PaddingValues(8.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(viewModel.currentCaptchaImages) { animal ->
                AnimalItem(
                    animal = animal,
                    onSelect = { viewModel.toggleSelection(animal) }
                )
            }
        }

        Spacer(modifier = Modifier.height(32.dp))

        if (viewModel.resultMessage.isNotEmpty()) {
            Text(
                text = viewModel.resultMessage,
                color = if (viewModel.resultMessage.contains("¡Correcto!")) Color(0xFF4CAF50) else Color.Red,
                fontWeight = FontWeight.Medium,
                modifier = Modifier.padding(bottom = 16.dp)
            )
        }

        Row(
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Button(
                onClick = { viewModel.verify() },
                colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primary)
            ) {
                Text("VERIFICAR")
            }

            OutlinedButton(
                onClick = { viewModel.generateNewCaptcha() }
            ) {
                Text("REINICIAR")
            }
        }
    }
}

@Composable
fun AnimalItem(
    animal: CaptchaAnimal,
    onSelect: () -> Unit
) {
    val borderColor = if (animal.isSelected) MaterialTheme.colorScheme.primary else Color.Transparent
    val borderStroke = if (animal.isSelected) 4.dp else 0.dp

    Box(
        modifier = Modifier
            .size(130.dp)
            .clip(RoundedCornerShape(12.dp))
            .border(borderStroke, borderColor, RoundedCornerShape(12.dp))
            .clickable { onSelect() }
    ) {
        Image(
            painter = painterResource(id = animal.imageRes),
            contentDescription = animal.name,
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxSize()
        )
    }
}
