package com.example.paintapp

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.paintapp.ui.theme.PaintAppTheme

class WelcomeActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            PaintAppTheme {
                WelcomeScreen(
                    onInstructions = {
                        startActivity(Intent(this, InstructionsActivity::class.java))
                    },
                    onStartPaint = {
                        startActivity(Intent(this, MainActivity::class.java))
                    }
                )
            }
        }
    }
}

@Composable
fun WelcomeScreen(
    onInstructions: () -> Unit,
    onStartPaint: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("PaintApp", fontSize = 24.sp)

        Spacer(modifier = Modifier.height(24.dp))

        Button(onClick = onInstructions) {
            Text("Instrucciones")
        }

        Spacer(modifier = Modifier.height(16.dp))

        Button(onClick = onStartPaint) {
            Text("Paint")
        }
    }
}
