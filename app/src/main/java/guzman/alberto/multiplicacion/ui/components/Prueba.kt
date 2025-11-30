package guzman.alberto.multiplicacion.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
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
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.sp
import kotlin.random.Random

@Preview(showBackground = true)
@Composable
fun multi() {
    var respuesta by remember { mutableStateOf("") }
    var numeric1 by remember { mutableStateOf(random()) }
    var numeric2 by remember { mutableStateOf(random()) }

    var showDialog by remember { mutableStateOf(false) }
    var dialogText by remember { mutableStateOf("") }


    Column(modifier = Modifier.fillMaxSize()) {
        Row (
            Modifier
                .fillMaxSize()
                .weight(1f),
            Arrangement.SpaceEvenly){
            Box(
                Modifier
                    .fillMaxSize()
                    .weight(1f),contentAlignment = Alignment.Center){
                Column {
                    Text(" $numeric1 X $numeric2 ", fontSize = 100.sp)
                    Text("  = ", fontSize = 100.sp)
                }
            }
        }
        Box(
            Modifier
                .fillMaxSize()
                .weight(1f),contentAlignment = Alignment.Center){
            TextField(value = respuesta,
                onValueChange = { respuesta = it },
                label = { Text("Resultado")},
                singleLine = true,
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number))
        }
        Box(
            Modifier
                .fillMaxSize()
                .weight(1f),contentAlignment = Alignment.Center){
            Button(onClick = {
                val resultadoCorrecto = numeric1 * numeric2
                val respuestaUsuario = respuesta.toIntOrNull()

                if (respuestaUsuario == resultadoCorrecto) {
                    dialogText = "¡Correcto!"

                } else {
                    dialogText = "Incorrecto. La respuesta era $resultadoCorrecto"

                }
                showDialog = true
            }) {
                Text("Comprobar", fontSize = 60.sp)
            }
        }
    }

    if (showDialog) {
        AlertDialogExample(
            onDismissRequest = {
                showDialog = false
                numeric1 = random()
                numeric2 = random()
                respuesta = ""
            },
            onConfirmation = {
                showDialog = false
                numeric1 = random()
                numeric2 = random()
                respuesta = ""
            },
            title = "Resultado",
            text = dialogText
        )
    }
}

fun random(): Int {
    return Random.nextInt(1, 10)
}

@Composable
fun AlertDialogExample(
    onDismissRequest: () -> Unit,
    onConfirmation: () -> Unit,
    title: String,
    text: String
) {
    AlertDialog(
        title = {
            Text(text = title)
        },
        text = {
            Text(text = text)
        },
        onDismissRequest = {
            onDismissRequest()
        },
        confirmButton = {
            TextButton(
                onClick = {
                    onConfirmation()
                }
            ) {
                Text("OK")
            }
        }
    )
}