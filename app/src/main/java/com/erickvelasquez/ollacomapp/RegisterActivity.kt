package com.erickvelasquez.ollacomapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material.icons.outlined.Email
import androidx.compose.material.icons.outlined.Lock
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CheckboxDefaults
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
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.erickvelasquez.ollacomapp.ui.theme.OllaComAppTheme

class RegisterActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            OllaComAppTheme {
               RegisterContent()
            }
        }
    }
}

@Composable
fun RegisterContent() {
    var name by remember { mutableStateOf("") }
    var lastName by remember { mutableStateOf("") }
    var emailText by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var repeatedPassword by remember { mutableStateOf("") }
    var passwordVisible by remember { mutableStateOf(false) }
    var repeatedPasswordVisible by remember { mutableStateOf(false) }
    var registerButtonPressed by remember { mutableStateOf(false) }
    var termsAccepted by remember { mutableStateOf(false) }
    val termsError = registerButtonPressed && !termsAccepted
    val passwordsDoNotMatch = password.isNotBlank() &&
        repeatedPassword.isNotBlank() && password != repeatedPassword

    Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
        Column(
            modifier = Modifier
                .padding(innerPadding)
                .fillMaxSize()
                .background(Color(0xFFD6D3CE))
                .padding(30.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Image(
                painter = painterResource(R.drawable.olla_comun),
                contentDescription = "Logo de OllaComun",
                modifier = Modifier.fillMaxWidth(0.7f))
            Text(
                text = "Crear cuenta",
                modifier = Modifier.fillMaxWidth(),
                color = Color(0xFF3F6552),
                fontSize = 35.sp,
                fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.height(24.dp))

            Row(modifier = Modifier.fillMaxWidth()) {
                TextField(
                    value = name,
                    onValueChange = { name = it },
                    isError = registerButtonPressed && name.isBlank(),
                    placeholder = { Text("Nombre*") },
                    singleLine = true,
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier.weight(1f)
                )
                Spacer(modifier = Modifier.width(8.dp))
                TextField(
                    value = lastName,
                    onValueChange = { lastName = it },
                    isError = registerButtonPressed && lastName.isBlank(),
                    placeholder = { Text("Apellidos*") },
                    singleLine = true,
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier.weight(1.5f)
                )
            }
            Spacer(modifier = Modifier.height(16.dp))
            TextField(
                value = emailText,
                onValueChange = { emailText = it },
                isError = registerButtonPressed && emailText.isBlank(),
                placeholder = {
                    Row {
                        Icon(
                            imageVector = Icons.Outlined.Email,
                            contentDescription = "Icono correo"
                        )
                        Spacer(modifier = Modifier.width(15.dp))
                        Text("Correo Electrónico*")
                    }
                },
                singleLine = true,
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(modifier = Modifier.height(16.dp))
            TextField(
                value = password,
                onValueChange = { password = it },
                isError = registerButtonPressed && (password.isBlank() || passwordsDoNotMatch),
                visualTransformation = if (passwordVisible) {
                    VisualTransformation.None
                } else {
                    PasswordVisualTransformation()
                },
                trailingIcon = {
                    IconButton(onClick = { passwordVisible = !passwordVisible }) {
                        Icon(
                            imageVector = if (passwordVisible) {
                                Icons.Default.Visibility
                            } else {
                                Icons.Default.VisibilityOff
                            },
                            contentDescription = if (passwordVisible) {
                                "Ocultar contraseña"
                            } else {
                                "Mostrar contraseña"
                            }
                        )
                    }
                },
                placeholder = {
                    Row {
                        Icon(
                            imageVector = Icons.Outlined.Lock,
                            contentDescription = null
                        )
                        Spacer(modifier = Modifier.width(15.dp))
                        Text("Contraseña*")
                    }
                },
                singleLine = true,
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(modifier = Modifier.height(16.dp))
            TextField(
                value = repeatedPassword,
                onValueChange = { repeatedPassword = it },
                isError = registerButtonPressed && (repeatedPassword.isBlank() || passwordsDoNotMatch),
                visualTransformation = if (repeatedPasswordVisible) {
                    VisualTransformation.None
                } else {
                    PasswordVisualTransformation()
                },
                trailingIcon = {
                    IconButton(onClick = { repeatedPasswordVisible = !repeatedPasswordVisible }) {
                        Icon(
                            imageVector = if (repeatedPasswordVisible) {
                                Icons.Default.Visibility
                            } else {
                                Icons.Default.VisibilityOff
                            },
                            contentDescription = if (repeatedPasswordVisible) {
                                "Ocultar contraseña repetida"
                            } else {
                                "Mostrar contraseña repetida"
                            }
                        )
                    }
                },
                placeholder = { Text("Repetir contraseña*") },
                singleLine = true,
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(modifier = Modifier.height(8.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Checkbox(
                    checked = termsAccepted,
                    onCheckedChange = { termsAccepted = it },
                    colors = CheckboxDefaults.colors(
                        uncheckedColor = if (termsError) Color.Red else Color.Gray
                    )
                )
                Text(
                    text = "Acepto los términos y condiciones",
                    modifier = Modifier.clickable { termsAccepted = !termsAccepted },
                    color = if (termsError) Color.Red else Color.Black
                )
            }
            Spacer(modifier = Modifier.height(8.dp))

            Button(
                onClick = { registerButtonPressed = true },
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFF3F6552),
                    contentColor = Color.White
                )
            ) {
                Text(
                    text = "Registrarse",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    fontFamily = FontFamily.Serif
                )
            }
            Spacer(modifier = Modifier.height(16.dp))
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text("¿Tienes ya una cuenta?")
                TextButton(onClick = {}) {
                    Text(
                        text = "Iniciar sesión",
                        color = Color(0xFFB17259),
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun RegisterContentPreview() {
    OllaComAppTheme {
        RegisterContent()
    }
}
