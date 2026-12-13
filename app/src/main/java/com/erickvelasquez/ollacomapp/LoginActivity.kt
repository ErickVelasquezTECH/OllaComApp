package com.erickvelasquez.ollacomapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.scrollable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Email
import androidx.compose.material.icons.outlined.Lock
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonColors
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.erickvelasquez.ollacomapp.ui.theme.OllaComAppTheme

class LoginComponent : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            OllaComAppTheme {
                LoginContent()
            }
        }
    }
}

@Composable
fun LoginContent() {
    Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
        Column(
            modifier = Modifier
                .padding(innerPadding)
                .fillMaxSize()
                .background(Color(0xFFd6d3ce))
                .padding(30.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Image(
                painter = painterResource(R.drawable.olla_comun),
                contentDescription = "Logo de OllaComun"
            )
            Column(
                modifier = Modifier
                    .fillMaxWidth()

            ) {
                Text(
                    text = "Bienvenido",
                    style = TextStyle(
                        color = Color(0xFF57744D),
                        fontSize = 25.sp,
                        fontWeight = FontWeight.Bold
                    )
                )
                Spacer(
                    modifier = Modifier.height(5.dp)
                )
                Text(
                    text = "Gestiona alimentos y organiza donaciones en un solo lugar",
                    style = TextStyle(
                        fontSize = 15.sp,
                    )
                )
            }
            Spacer(
                modifier = Modifier.height(30.dp)
            )
            val texto by remember { mutableStateOf("") }
            TextField(
                value = texto,
                onValueChange = {},
                placeholder = {
                    Row() {
                        Icon(
                            imageVector = Icons.Outlined.Email,
                            contentDescription = "Icono de correo"
                        )
                        Spacer(
                            modifier = Modifier.width(15.dp)
                        )
                        Text(
                            text = "Correo Electrónico"
                        )
                    }
                },
                singleLine = true,

                shape = RoundedCornerShape(12.dp),
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(
                modifier = Modifier.height(25.dp)
            )
            TextField(
                value = "",
                onValueChange = {},
                placeholder = {
                    Row() {

                        Icon(
                            imageVector = Icons.Outlined.Lock,
                            contentDescription = "Icono de candado contraseña"
                        )
                        Spacer(
                            modifier = Modifier.width(15.dp)
                        )

                        Text(
                            text = "Contraseña"
                        )
                    }

                },
                singleLine = true,

                shape = RoundedCornerShape(12.dp),
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(
                modifier = Modifier.height(30.dp)
            )
            Text(
                text = "¿Olvidaste tu contraseña?",
                style = TextStyle(
                    color = Color(0xFFb17259),
                    fontWeight = FontWeight.Bold,
                    fontSize = 20.sp
                )

            )
            Spacer(
                modifier = Modifier.height(30.dp)
            )
            Button(
                onClick = {},
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFF57744D),
                    contentColor = Color.White
                )
                ) {
                Text(
                    text = "Iniciar sesión"
                )
            }
            Spacer(
                modifier = Modifier.height(30.dp)
            )
            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "¿No tienes cuenta?"
                )
                Spacer(
                    modifier = Modifier.width(18.dp)
                )
                Text(
                    text = "Crear cuenta",
                    style = TextStyle(
                        color = Color(0xFFb17259)
                    )
                )
            }

        }
    }
}


@Preview(showBackground = true)
@Composable
fun LoginContentPreview() {
    OllaComAppTheme {
        LoginContent()
    }
}
