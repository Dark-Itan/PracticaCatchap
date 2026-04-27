package com.gomez.feacture.Captcha

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.gomez.feacture.Captcha.presentation.screens.CaptchaScreen
import com.gomez.feacture.Captcha.ui.theme.MyApplicationTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyApplicationTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    CaptchaContent(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}

@Composable
fun CaptchaContent(modifier: Modifier = Modifier) {
    Box(modifier = modifier) {
        CaptchaScreen()
    }
}
