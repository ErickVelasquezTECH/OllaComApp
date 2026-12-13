package com.erickvelasquez.ollacomapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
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
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material.icons.outlined.Email
import androidx.compose.material.icons.outlined.Lock
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.erickvelasquez.ollacomapp.ui.theme.OllaComAppTheme

class LoginActivity : ComponentActivity() {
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
    var emailText by remember { mutableStateOf("") }
    var passwordVisible by remember { mutableStateOf(false) }
    var password by remember{mutableStateOf("")}
    var loginButtonPressed by remember { mutableStateOf(false) }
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
                        color = Color(0xFF3f6552),
                        fontSize = 35.sp,
                        fontWeight = FontWeight.Bold
                    )
                )
                Spacer(
                    modifier = Modifier.height(5.dp)
                )
                Text(
                    text = "Gestiona alimentos y organiza donaciones en un solo lugar",
                    style = TextStyle(
                        fontSize = 16.sp,
                    )
                )
            }
            Spacer(
                modifier = Modifier.height(30.dp)
            )
            TextField(
                value = emailText,
                onValueChange = {newEmailText -> emailText=newEmailText},
                isError = loginButtonPressed && emailText.isBlank(),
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
                value = password,
                onValueChange = { newPassword -> password=newPassword},
                isError = loginButtonPressed && password.isBlank(),
                visualTransformation = if (passwordVisible) VisualTransformation.None else PasswordVisualTransformation(),
                trailingIcon = {
                    val image = if (passwordVisible) Icons.Default.Visibility else Icons.Default.VisibilityOff
                    IconButton(
                        onClick = {passwordVisible = !passwordVisible}
                    ) {
                        Icon(
                            imageVector = image,
                            contentDescription =
                                if (passwordVisible) {
                                "Ocultar contraseña"
                            } else {
                                "Mostrar contraseña"
                            }
                        )
                    }
                },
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
            TextButton(onClick = {}) {
                Text(
                    text = "¿Olvidaste tu contraseña?",
                    style = TextStyle(
                        color = Color(0xFFb17259),
                        fontWeight = FontWeight.Bold,
                        textDecoration = TextDecoration.Underline,
                        fontSize = 16.sp
                    )
                )
            }
            Spacer(
                modifier = Modifier.height(30.dp)
            )
            Button(
                onClick = { loginButtonPressed = true },
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFF3f6552),
                    contentColor = Color.White
                )
                ) {
                Text(
                    text = "Iniciar sesión",
                    style = TextStyle(
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold,
                        fontFamily = FontFamily.Serif
                    )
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
                TextButton(onClick = {}) {
                    Text(
                        text = "Crear cuenta",
                        style = TextStyle(
                            color = Color(0xFFb17259),
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold
                        )
                    )
                }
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
