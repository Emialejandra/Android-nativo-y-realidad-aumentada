
package com.example.tallerandroidnativo

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.tallerandroidnativo.ui.theme.TallerAndroidNativoTheme

private val Azul = Color(0xFF123B63)
private val Verde = Color(0xFF218568)
private val Fondo = Color(0xFFF1F6F8)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            TallerAndroidNativoTheme {
                AppPrincipal()
            }
        }
    }
}

@Composable
fun AppPrincipal() {
    var pantallaActual by remember { mutableStateOf(false) }
    var nombreIngresado by remember { mutableStateOf("") }
    var mensaje by remember { mutableStateOf("") }

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        containerColor = Fondo
    ) { innerPadding ->

        if (!pantallaActual) {
            PantallaPrincipal(
                nombreIngresado = nombreIngresado,
                onNombreChange = {
                    nombreIngresado = it
                    mensaje = ""
                },
                mensaje = mensaje,
                onSaludar = {
                    mensaje = if (nombreIngresado.isBlank()) {
                        "Por favor, escribe tu nombre."
                    } else {
                        "¡Hola, $nombreIngresado! ¡Bienvenido/a!"
                    }
                },
                onNavegar = { pantallaActual = true },
                modifier = Modifier.padding(innerPadding)
            )
        } else {
            SegundaPantalla(
                onRegresar = { pantallaActual = false },
                modifier = Modifier.padding(innerPadding)
            )
        }
    }
}

@Composable
fun PantallaPrincipal(
    nombreIngresado: String,
    onNombreChange: (String) -> Unit,
    mensaje: String,
    onSaludar: () -> Unit,
    onNavegar: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .background(Fondo)
            .verticalScroll(rememberScrollState())
            .padding(20.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "EXPLORA EL MUNDO",
            fontSize = 13.sp,
            fontWeight = FontWeight.Bold,
            color = Verde,
            letterSpacing = 3.sp
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = "Mi primera app nativa",
            fontSize = 27.sp,
            fontWeight = FontWeight.ExtraBold,
            color = Azul,
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = "Una experiencia creada con Kotlin y Jetpack Compose",
            fontSize = 14.sp,
            color = Color.DarkGray,
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(22.dp))

        MountainIllustration(
            modifier = Modifier
                .fillMaxWidth()
                .height(220.dp)
        )

        Spacer(modifier = Modifier.height(22.dp))

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(22.dp),
            colors = CardDefaults.cardColors(
                containerColor = Color.White
            ),
            elevation = CardDefaults.cardElevation(4.dp)
        ) {
            Column(
                modifier = Modifier.padding(20.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "¡Bienvenido/a!",
                    fontSize = 23.sp,
                    fontWeight = FontWeight.Bold,
                    color = Azul
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = "Estudiante: Emilia Tana",
                    fontSize = 16.sp,
                    color = Color.DarkGray,
                    fontWeight = FontWeight.Medium
                )

                Spacer(modifier = Modifier.height(12.dp))

                Text(
                    text = "Descubre, aprende y disfruta de esta pequeña experiencia digital.",
                    fontSize = 14.sp,
                    color = Color.Gray,
                    textAlign = TextAlign.Center
                )
            }
        }

        Spacer(modifier = Modifier.height(22.dp))

        OutlinedTextField(
            value = nombreIngresado,
            onValueChange = onNombreChange,
            label = { Text("Escribe tu nombre") },
            placeholder = { Text("Ejemplo: María") },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true,
            shape = RoundedCornerShape(14.dp)
        )

        Spacer(modifier = Modifier.height(14.dp))

        Button(
            onClick = onSaludar,
            modifier = Modifier
                .fillMaxWidth()
                .height(52.dp),
            shape = RoundedCornerShape(14.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = Verde
            )
        ) {
            Text(
                text = "Saludar",
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold
            )
        }

        if (mensaje.isNotEmpty()) {
            Spacer(modifier = Modifier.height(12.dp))

            Text(
                text = mensaje,
                color = Verde,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center
            )
        }

        Spacer(modifier = Modifier.height(14.dp))

        OutlinedButton(
            onClick = onNavegar,
            modifier = Modifier
                .fillMaxWidth()
                .height(52.dp),
            shape = RoundedCornerShape(14.dp)
        ) {
            Text(
                text = "Descubrir más",
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold
            )
        }

        Spacer(modifier = Modifier.height(20.dp))
    }
}

@Composable
fun MountainIllustration(modifier: Modifier = Modifier) {
    Canvas(modifier = modifier) {

        // Cielo con degradado
        drawRoundRect(
            brush = Brush.verticalGradient(
                colors = listOf(
                    Color(0xFF45B6D8),
                    Color(0xFFD4F2F5)
                )
            ),
            size = size,
            cornerRadius = CornerRadius(24.dp.toPx())
        )

        // Sol
        drawCircle(
            color = Color(0xFFFFD166),
            radius = size.height * 0.11f,
            center = Offset(
                size.width * 0.78f,
                size.height * 0.25f
            )
        )

        // Nubes
        drawCircle(
            color = Color.White.copy(alpha = 0.85f),
            radius = 17.dp.toPx(),
            center = Offset(size.width * 0.18f, size.height * 0.25f)
        )
        drawCircle(
            color = Color.White.copy(alpha = 0.85f),
            radius = 22.dp.toPx(),
            center = Offset(size.width * 0.22f, size.height * 0.23f)
        )
        drawCircle(
            color = Color.White.copy(alpha = 0.85f),
            radius = 16.dp.toPx(),
            center = Offset(size.width * 0.27f, size.height * 0.26f)
        )

        // Montaña izquierda
        val montanaIzquierda = Path().apply {
            moveTo(0f, size.height * 0.88f)
            lineTo(size.width * 0.32f, size.height * 0.30f)
            lineTo(size.width * 0.64f, size.height * 0.88f)
            close()
        }

        drawPath(
            montanaIzquierda,
            Color(0xFF7899A7)
        )

        // Nieve izquierda
        val nieveIzquierda = Path().apply {
            moveTo(size.width * 0.22f, size.height * 0.49f)
            lineTo(size.width * 0.32f, size.height * 0.30f)
            lineTo(size.width * 0.43f, size.height * 0.50f)
            lineTo(size.width * 0.34f, size.height * 0.46f)
            lineTo(size.width * 0.29f, size.height * 0.51f)
            close()
        }

        drawPath(nieveIzquierda, Color.White)

        // Montaña derecha
        val montanaDerecha = Path().apply {
            moveTo(size.width * 0.30f, size.height * 0.92f)
            lineTo(size.width * 0.66f, size.height * 0.19f)
            lineTo(size.width, size.height * 0.92f)
            close()
        }

        drawPath(
            montanaDerecha,
            Color(0xFF426C83)
        )

        // Nieve derecha
        val nieveDerecha = Path().apply {
            moveTo(size.width * 0.54f, size.height * 0.43f)
            lineTo(size.width * 0.66f, size.height * 0.19f)
            lineTo(size.width * 0.80f, size.height * 0.47f)
            lineTo(size.width * 0.69f, size.height * 0.40f)
            lineTo(size.width * 0.64f, size.height * 0.48f)
            close()
        }

        drawPath(nieveDerecha, Color.White)

        // Bosque en primer plano
        val bosque = Path().apply {
            moveTo(0f, size.height * 0.82f)
            lineTo(size.width * 0.18f, size.height * 0.68f)
            lineTo(size.width * 0.34f, size.height * 0.87f)
            lineTo(size.width * 0.48f, size.height * 0.74f)
            lineTo(size.width * 0.67f, size.height * 0.88f)
            lineTo(size.width * 0.83f, size.height * 0.70f)
            lineTo(size.width, size.height * 0.84f)
            lineTo(size.width, size.height)
            lineTo(0f, size.height)
            close()
        }

        drawPath(bosque, Color(0xFF246B59))
    }
}

@Composable
fun SegundaPantalla(
    onRegresar: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .background(Fondo)
            .verticalScroll(rememberScrollState())
            .padding(20.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "DESCUBRE Y APRENDE",
            fontSize = 13.sp,
            fontWeight = FontWeight.Bold,
            color = Verde,
            letterSpacing = 2.sp
        )

        Spacer(modifier = Modifier.height(10.dp))

        Text(
            text = "Explora las montañas",
            fontSize = 27.sp,
            fontWeight = FontWeight.ExtraBold,
            color = Azul,
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(12.dp))

        MountainIllustration(
            modifier = Modifier
                .fillMaxWidth()
                .height(170.dp)
        )

        Spacer(modifier = Modifier.height(20.dp))

        Text(
            text = "La aventura comienza aquí",
            fontSize = 21.sp,
            fontWeight = FontWeight.Bold,
            color = Azul
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = "Las montañas nos invitan a conocer nuevos paisajes, valorar la naturaleza y descubrir todo lo que nos rodea.",
            fontSize = 15.sp,
            color = Color.DarkGray,
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(22.dp))

        TarjetaInformativa(
            titulo = "Naturaleza",
            descripcion = "Conoce la belleza de los paisajes, bosques y montañas.",
            numero = "01"
        )

        TarjetaInformativa(
            titulo = "Aventura",
            descripcion = "Cada recorrido representa una oportunidad para aprender y explorar.",
            numero = "02"
        )

        TarjetaInformativa(
            titulo = "Aprendizaje",
            descripcion = "La tecnología nos permite crear experiencias digitales interactivas.",
            numero = "03"
        )

        Spacer(modifier = Modifier.height(22.dp))

        Button(
            onClick = onRegresar,
            modifier = Modifier
                .fillMaxWidth()
                .height(52.dp),
            shape = RoundedCornerShape(14.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = Verde
            )
        ) {
            Text(
                text = "Volver al inicio",
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold
            )
        }

        Spacer(modifier = Modifier.height(20.dp))
    }
}

@Composable
fun TarjetaInformativa(
    titulo: String,
    descripcion: String,
    numero: String
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 7.dp),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color.White
        ),
        elevation = CardDefaults.cardElevation(3.dp)
    ) {
        Row(
            modifier = Modifier.padding(18.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Surface(
                shape = RoundedCornerShape(12.dp),
                color = Color(0xFFE1F2EC)
            ) {
                Text(
                    text = numero,
                    modifier = Modifier.padding(
                        horizontal = 14.dp,
                        vertical = 12.dp
                    ),
                    color = Verde,
                    fontWeight = FontWeight.ExtraBold,
                    fontSize = 18.sp
                )
            }

            Spacer(modifier = Modifier.width(15.dp))

            Column {
                Text(
                    text = titulo,
                    fontSize = 17.sp,
                    fontWeight = FontWeight.Bold,
                    color = Azul
                )

                Spacer(modifier = Modifier.height(4.dp))

                Text(
                    text = descripcion,
                    fontSize = 13.sp,
                    color = Color.DarkGray
                )
            }
        }
    }
}
