package com.aero.lab06

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import android.content.res.Configuration
import androidx.compose.animation.animateColor
import androidx.compose.animation.core.*
import com.aero.lab06.ui.theme.Lab06Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Lab06Theme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    AppNavigation(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}

@Composable
fun AppNavigation(modifier: Modifier = Modifier) {
    var currentScreen by remember { mutableStateOf<Screen>(Screen.First) }

    when (val screen = currentScreen) {
        is Screen.First -> {
            FirstScreen(
                onNavigateToSecond = { text ->
                    currentScreen = Screen.Second(text)
                },
                onNavigateToThird = {
                    currentScreen = Screen.Third
                }
            )
        }
        is Screen.Second -> {
            SecondScreen(
                text = screen.text,
                onBack = {
                    currentScreen = Screen.First
                },
                onNavigateToThird = {
                    currentScreen = Screen.Third
                }
            )
        }
        is Screen.Third -> {
            ThirdScreen(
                onBack = {
                    currentScreen = Screen.First
                }
            )
        }
    }
}

sealed class Screen {
    object First : Screen()
    data class Second(val text: String) : Screen()
    object Third : Screen()
}

// @OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FirstScreen(onNavigateToSecond: (String) -> Unit, onNavigateToThird: () -> Unit) {
    var nombre by remember { mutableStateOf("") }
    var lugar by remember { mutableStateOf("") }
    var categoria by remember { mutableStateOf("") }
    var avancePresupuesto by remember { mutableStateOf("") }
    var presupuestoCompleto by remember { mutableStateOf("") }
    var fechaRegistro by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp, vertical = 32.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp, Alignment.CenterVertically),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "Registro de Proyecto",
            fontSize = 24.sp,
            modifier = Modifier.padding(bottom = 16.dp)
        )

        // Fila 1: Nombre y Lugar
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            OutlinedTextField(
                value = nombre,
                onValueChange = { nombre = it },
                label = { Text("Nombre del Proyecto") },
                modifier = Modifier.weight(1f)
            )

            OutlinedTextField(
                value = lugar,
                onValueChange = { lugar = it },
                label = { Text("Lugar") },
                modifier = Modifier.weight(1f)
            )
        }

        // Fila 2: Categoría
        OutlinedTextField(
            value = categoria,
            onValueChange = { categoria = it },
            label = { Text("Categoría") },
            modifier = Modifier.fillMaxWidth()
        )

        // Fila 3: Presupuestos
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            OutlinedTextField(
                value = avancePresupuesto,
                onValueChange = { avancePresupuesto = it },
                label = { Text("Avance Presupuesto") },
                modifier = Modifier.weight(1f)
            )

            OutlinedTextField(
                value = presupuestoCompleto,
                onValueChange = { presupuestoCompleto = it },
                label = { Text("Presupuesto Total") },
                modifier = Modifier.weight(1f)
            )
        }

        // Fila 4: Fecha de Registro
        OutlinedTextField(
            value = fechaRegistro,
            onValueChange = { fechaRegistro = it },
            label = { Text("Fecha de Registro") },
            modifier = Modifier.fillMaxWidth()
        )

        // Botones
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp, Alignment.CenterHorizontally)
        ) {
            Button(
                onClick = {
                    // Crear string con todos los datos del proyecto
                    val proyectoData = "Nombre: $nombre\nLugar: $lugar\nCategoría: $categoria\n" +
                            "Avance: $avancePresupuesto\nPresupuesto: $presupuestoCompleto\n" +
                            "Fecha: $fechaRegistro"
                    onNavigateToSecond(proyectoData)
                }
            ) {
                Text("Guardar Proyecto")
            }

            Button(
                onClick = {
                    nombre = ""
                    lugar = ""
                    categoria = ""
                    avancePresupuesto = ""
                    presupuestoCompleto = ""
                    fechaRegistro = ""
                }
            ) {
                Text("Limpiar")
            }
        }

        // Botón sutil para navegar a la tercera pantalla
        TextButton(
            onClick = onNavigateToThird,
            modifier = Modifier.padding(top = 8.dp)
        ) {
            Text("Ver animación", fontSize = 14.sp)
        }
    }
}

@Composable
fun SecondScreen(text: String, onBack: () -> Unit, onNavigateToThird: () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "Segunda Pantalla",
            fontSize = 24.sp,
            modifier = Modifier.padding(bottom = 16.dp)
        )

        Text(
            text = "Texto recibido: $text",
            fontSize = 18.sp,
            modifier = Modifier.padding(vertical = 16.dp)
        )

        Button(
            onClick = onBack,
            modifier = Modifier.padding(top = 16.dp)
        ) {
            Text(text = "Volver")
        }

        // Botón sutil para navegar a la tercera pantalla
        TextButton(
            onClick = onNavigateToThird,
            modifier = Modifier.padding(top = 8.dp)
        ) {
            Text("Ver animación", fontSize = 14.sp)
        }
    }
}

@Composable
fun ThirdScreen(onBack: () -> Unit) {
    var isAnimating by remember { mutableStateOf(false) }

    val infiniteTransition = rememberInfiniteTransition(label = "circleAnimation")

    val animatedSize by infiniteTransition.animateFloat(
        initialValue = 100f,
        targetValue = 300f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 1000, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "sizeAnimation"
    )

    val animatedColor by infiniteTransition.animateColor(
        initialValue = Color(0xFF6200EE),
        targetValue = Color(0xFF03DAC5),
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 2000, easing = LinearEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "colorAnimation"
    )

    val animatedAlpha by infiniteTransition.animateFloat(
        initialValue = 0.5f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 1000, easing = LinearEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "alphaAnimation"
    )

    val currentSize = if (isAnimating) animatedSize else 100f
    val currentColor = if (isAnimating) animatedColor else Color(0xFF6200EE)
    val currentAlpha = if (isAnimating) animatedAlpha else 1f

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "Animación de Círculo Mejorada",
            fontSize = 24.sp,
            modifier = Modifier.padding(bottom = 32.dp)
        )

        Canvas(
            modifier = Modifier
                .size(350.dp)
                .padding(16.dp)
        ) {
            drawCircle(
                color = currentColor.copy(alpha = currentAlpha),
                radius = currentSize
            )
        }

        Button(
            onClick = { isAnimating = !isAnimating },
            modifier = Modifier.padding(top = 32.dp)
        ) {
            Text(text = if (isAnimating) "Detener Animación" else "Animar Círculo")
        }

        OutlinedButton(
            onClick = onBack,
            modifier = Modifier.padding(top = 16.dp)
        ) {
            Text(text = "Volver al Inicio")
        }
    }
}

// Previews

@Preview(showBackground = true)
@Preview(showBackground = true, uiMode = Configuration.UI_MODE_NIGHT_YES)
@Composable
fun FirstScreenPreview() {
    Lab06Theme {
        FirstScreen(onNavigateToSecond = {}, onNavigateToThird = {})
    }
}

@Preview(device = "spec:parent=pixel_7_pro,orientation=landscape", showSystemUi = true, showBackground = false)
@Preview(showBackground = true, uiMode = Configuration.UI_MODE_NIGHT_YES, showSystemUi = true,
    device = "spec:parent=pixel_5,orientation=landscape"
)
@Composable
fun SecondScreenPreview() {
    Lab06Theme {
        SecondScreen(text = "Texto de ejemplo", onBack = {}, onNavigateToThird = {})
    }
}

@Preview(showBackground = true)
@Preview(showBackground = true, uiMode = Configuration.UI_MODE_NIGHT_YES)
@Composable
fun ThirdScreenPreview() {
    Lab06Theme {
        ThirdScreen(onBack = {})
    }
}
