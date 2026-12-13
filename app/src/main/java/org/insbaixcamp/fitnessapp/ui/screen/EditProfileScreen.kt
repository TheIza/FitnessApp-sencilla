
package org.insbaixcamp.fitnessapp.ui.screen

import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.foundation.layout.imePadding
import coil3.compose.AsyncImage
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import org.insbaixcamp.fitnessapp.R
import org.insbaixcamp.fitnessapp.ui.component.MenuDesplegable
import org.insbaixcamp.fitnessapp.ui.component.OutlinedDatePickerField

@Composable
fun EditProfileScreen(
    nom: String,
    onNomChange: (String) -> Unit,
    email: String,
    onEmailChange: (String) -> Unit,
    dataNaixament: String,
    onNaixamentChange: (String) -> Unit,
    genere: String,
    onGenreChange: (String) -> Unit,
    onEditar: () -> Unit,
    pes: String,
    onPesChange: (String) -> Unit,
    altura: String,
    onAlturaChange: (String) -> Unit,
    foto: Uri?,
    onFotoChange: (Uri?) -> Unit,
    objectiu: String,
    onObjectiuChange: (String) -> Unit,
    onGuardar: () -> Unit,
    onCancelar: () -> Unit
) {

    val selectorImagen = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.GetContent()
    ) { uri ->
        if (uri != null) {
            onFotoChange(uri)
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .imePadding()
            .verticalScroll(rememberScrollState())
            .padding(start = 16.dp, end = 16.dp, bottom = 24.dp)
    ) {

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 6.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(
                onClick = onEditar,
                modifier = Modifier.size(40.dp)
            ) {
                Icon(
                    painter = painterResource(android.R.drawable.ic_menu_rotate),
                    contentDescription = "Editar perfil",
                    modifier = Modifier.size(20.dp)
                )
            }

            Text(
                "Editar Perfil",
                modifier = Modifier.padding(start = 8.dp),
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold
            )
        }

        Text(
            "Foto de perfil",
            modifier = Modifier.padding(start = 8.dp, top = 20.dp),
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold
        )

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 5.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {

            AsyncImage(
                model = foto ?: R.drawable.ic_launcher_foreground,
                contentDescription = "Foto de perfil",
                modifier = Modifier
                    .size(90.dp)
                    .clip(RoundedCornerShape(16.dp))
            )

            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(7.dp),
                modifier = Modifier.padding(end = 4.dp)
            ) {

                Button(
                    onClick = {
                        selectorImagen.launch("image/*")
                    },
                    modifier = Modifier
                        .width(200.dp)
                        .height(40.dp),
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFFE5F2EC),
                        contentColor = Color(0xFF348F70)
                    )
                ) {
                    Icon(
                        painter = painterResource(android.R.drawable.ic_menu_camera),
                        contentDescription = "Canviar foto",
                        modifier = Modifier.size(18.dp)
                    )
                    Text("Canviar foto")
                }

                Button(
                    onClick = {
                        onFotoChange(null)
                    },
                    modifier = Modifier
                        .width(200.dp)
                        .height(40.dp),
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFFFCEBEC),
                        contentColor = Color(0xFFE53935)
                    )
                ) {
                    Icon(
                        painter = painterResource(android.R.drawable.ic_menu_delete),
                        contentDescription = "Eliminar foto",
                        modifier = Modifier.size(18.dp)
                    )
                    Text("Eliminar foto")
                }
            }
        }

        Text(
            "Dades personals",
            modifier = Modifier.padding(start = 8.dp, top = 2.dp),
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold
        )

        Column(
            modifier = Modifier.padding(horizontal = 4.dp)
        ) {

            OutlinedTextField(
                value = nom,
                onValueChange = { onNomChange(it) },
                label = { Text("Nom complert") },
                modifier = Modifier
                    .padding(vertical = 4.dp)
                    .fillMaxWidth()
            )

            OutlinedTextField(
                value = email,
                onValueChange = { onEmailChange(it) },
                label = { Text("Correu electrònic") },
                modifier = Modifier
                    .padding(vertical = 4.dp)
                    .fillMaxWidth()
            )

            var birthDate by remember {
                mutableStateOf(
                    runCatching {
                        java.text.SimpleDateFormat("dd/MM/yyyy", java.util.Locale.getDefault())
                            .apply { timeZone = java.util.TimeZone.getTimeZone("UTC") }
                            .parse(dataNaixament)?.time
                    }.getOrNull()
                )
            }

            OutlinedDatePickerField(
                label = "Data de naixement",
                selectedDateMillis = birthDate,
                onDateSelected = { millis ->
                    birthDate = millis

                    val formatter = java.text.SimpleDateFormat(
                        "dd/MM/yyyy",
                        java.util.Locale.getDefault()
                    )

                    formatter.timeZone = java.util.TimeZone.getTimeZone("UTC")
                    val fechaString = formatter.format(
                        java.util.Date(millis)
                    )

                    onNaixamentChange(fechaString)
                },
                modifier = Modifier
                    .padding(vertical = 4.dp)
                    .fillMaxWidth()
            )

            MenuDesplegable(
                label = "Gènere",
                opcions = listOf(
                    "Dona",
                    "Home",
                    "Preferixo no dir-ho"
                ),
                valorSeleccionat = genere,
                onValorSeleccionat = { nouGenere ->
                    onGenreChange(nouGenere)
                },
                modifier = Modifier
                    .padding(vertical = 4.dp)
                    .fillMaxWidth()
            )

            Text(
                "Dades Fisiques",
                modifier = Modifier.padding(start = 8.dp, top = 6.dp),
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold
            )

            Row(
                modifier = Modifier.fillMaxWidth()
            ) {

                OutlinedTextField(
                    value = altura,
                    onValueChange = { nuevaAltura ->
                        if (nuevaAltura.all { it.isDigit() } && nuevaAltura.length <= 3) onAlturaChange(nuevaAltura)
                    },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    label = { Text("Altura (cm)") },
                    modifier = Modifier
                        .weight(1f)
                        .padding(4.dp)
                )

                OutlinedTextField(
                    value = pes,
                    onValueChange = { nuevoPeso ->
                        if (nuevoPeso.all { it.isDigit() } && nuevoPeso.length <= 3) onPesChange(nuevoPeso)
                    },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    label = { Text("Pes (kg)") },
                    modifier = Modifier
                        .weight(1f)
                        .padding(4.dp)
                )
            }

            Text(
                "Objectiu",
                modifier = Modifier.padding(start = 8.dp, top = 6.dp),
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold
            )

            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {

                MenuDesplegable(
                    label = "Objectiu",
                    opcions = listOf(
                        "Guanyar massa muscular",
                        "Perdre greix",
                        "Mantenir pes"
                    ),
                    valorSeleccionat = objectiu,
                    onValorSeleccionat = { nouObjectiu ->
                        onObjectiuChange(nouObjectiu)
                    },
                    modifier = Modifier
                        .weight(1f)
                        .padding(4.dp)
                )
            }

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 20.dp),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {

                Button(
                    onClick = onGuardar,
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFFE5F2EC),
                        contentColor = Color(0xFF348F70)
                    ),
                    modifier = Modifier.weight(1f).padding(horizontal = 8.dp)
                ) {
                    Text("Guardar canvis")
                }

                Button(
                    onClick = onCancelar,
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFFFCEBEC),
                        contentColor = Color(0xFFE53935)
                    ),
                    modifier = Modifier.weight(1f).padding(horizontal = 8.dp)
                ) {
                    Text("Cancel·lar")
                }
            }
        }
    }
}
