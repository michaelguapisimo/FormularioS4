package com.example.formulario.ui.screen

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.core.text.isDigitsOnly

@Composable
fun FormularioScreen() {
    var nombre by remember { mutableStateOf("") }
    var telefono by remember { mutableStateOf("") }
    var direecion by remember { mutableStateOf("") }
    var producto by remember { mutableStateOf("") }
    var cantidad by remember { mutableStateOf("") }
    var notasadicionales by remember { mutableStateOf("") }
    var mostrarEnvio by remember { mutableStateOf(false) }

    val snackbarHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()

    val nombreError = nombre.isBlank() || nombre.length < 3
    val telefonoError = telefono.isBlank() || !telefono.isDigitsOnly() || telefono.length < 8
    val direccionError = direecion.isBlank()
    val cantidadError = cantidad.isBlank() || !cantidad.isDigitsOnly() || cantidad.toInt() < 1
    val productoError = producto.isBlank()
    val habilitado = !nombreError && !telefonoError && !direccionError && !cantidadError && !productoError

    if (mostrarEnvio) {
        Envio(onBack = { mostrarEnvio = false })
    } else {
        Scaffold(snackbarHost = {
            SnackbarHost(hostState = snackbarHostState)
        }) {
            innerPadding ->
            Column(
                modifier = Modifier
                    .padding(innerPadding)
                    .padding(16.dp)
            ) {
                Text("Formulario Pedidos", style = MaterialTheme.typography.headlineMedium)
                Spacer(modifier = Modifier.height(20.dp))
                OutlinedTextField(
                    value = nombre,
                    onValueChange = { nombre = it },
                    label = { Text("Nombre") },
                    isError = nombreError,
                )
                Spacer(modifier = Modifier.height(10.dp))
                OutlinedTextField(
                    value = telefono,
                    onValueChange = { telefono = it },
                    label = { Text("Teléfono") },
                    isError = telefonoError,
                )
                Spacer(modifier = Modifier.height(10.dp))
                OutlinedTextField(
                    value = direecion,
                    onValueChange = { direecion = it },
                    label = { Text("Dirección") },
                    isError = direccionError,
                )
                Spacer(modifier = Modifier.height(10.dp))
                OutlinedTextField(
                    value = producto,
                    onValueChange = { producto = it },
                    label = { Text("Producto") },
                    isError = productoError,
                )
                Spacer(modifier = Modifier.height(10.dp))
                OutlinedTextField(
                    value = cantidad,
                    onValueChange = { cantidad = it },
                    label = { Text("Cantidad") },
                    isError = cantidadError,
                )
                Spacer(modifier = Modifier.height(10.dp))
                OutlinedTextField(
                    value = notasadicionales,
                    onValueChange = { notasadicionales = it },
                    label = { Text("Notas Adicionales") },
                )
                Spacer(modifier = Modifier.height(20.dp))

                Row {
                    Button(enabled = habilitado, onClick = {
                        mostrarEnvio = true
                    }) {
                        Text("Enviar pedido")
                    }
                    Spacer(modifier = Modifier.width(10.dp))
                    Button(onClick = {
                        nombre = ""
                        telefono = ""
                        direecion = ""
                        producto = ""
                        cantidad = ""
                        notasadicionales = ""
                    }) {
                        Text("Limpiar formulario")
                    }
                }
            }
        }
    }
}



@Preview
@Composable
fun FormularioScreenPreview() {
    FormularioScreen()
}