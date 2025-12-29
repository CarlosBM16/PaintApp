package com.example.paintapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.paintapp.ui.theme.PaintAppTheme

class InstructionsActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            PaintAppTheme {
                InstructionsScreen()
            }
        }
    }
}

@Composable
fun InstructionsScreen() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(14.dp)
            .verticalScroll(rememberScrollState())
    ) {
        Text("Instrucciones", fontSize = 25.sp)

        Spacer(modifier = Modifier.height(15.dp))

        Text(
            """
                Bienvenido a tu lienzo digital. Aquí tienes algunas funciones clave para empezar a dibujar:
            
                • **Selecciona un color:** Escoge el color que quieras usar para tus trazos.
                • **Ajusta el tamaño del pincel:** Modifica el grosor de tu pincel según tus necesidades.
                • **Usa el borrador:** Elimina cualquier parte del dibujo que no te guste.
                • **Reset:** Limpia todo el lienzo y empieza desde cero.
                • **Guardar:** Guarda tu obra directamente en la galería para no perderla.
                """
                .trimIndent()
        )
    }
}
