package org.insbaixcamp.fitnessapp

import android.os.Bundle
import android.net.Uri
import androidx.activity.compose.BackHandler
import androidx.compose.material3.Surface
import androidx.compose.ui.graphics.Color
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.FitnessCenter
import androidx.compose.material.icons.filled.MonitorWeight
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.compose.ui.tooling.preview.Preview
import org.insbaixcamp.fitnessapp.ui.screen.EditProfileScreen
import org.insbaixcamp.fitnessapp.ui.screen.ProfileScreen
import org.insbaixcamp.fitnessapp.ui.screen.TrainingScreen
import org.insbaixcamp.fitnessapp.ui.screen.WeightTrackingScreen
import org.insbaixcamp.fitnessapp.ui.theme.FitnessAppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            FitnessAppTheme {
                FitnessApp()
            }
        }
    }
}

private sealed class BottomNavItem(val route: String, val title: String, val icon: ImageVector) {
    data object Training : BottomNavItem("training", "Entrenament", Icons.Default.FitnessCenter)
    data object Tracking : BottomNavItem("tracking", "Seguiment", Icons.Default.MonitorWeight)
    data object Profile : BottomNavItem("profile", "Perfil", Icons.Default.Person)
}

@Composable
fun FitnessApp() {
    val navController = rememberNavController()
    var nom by remember { mutableStateOf("Laia Soler") }
    var email by remember { mutableStateOf("laia.soler@exemple.com") }
    var dataNaixement by remember { mutableStateOf("15/10/1999") }
    var genere by remember { mutableStateOf("Dona") }
    var editant by remember { mutableStateOf(false) }
    var pes by remember { mutableIntStateOf(0) }
    var altura by remember { mutableIntStateOf(0) }
    var pesObjectiu by remember { mutableStateOf(55.0) }

    var objectiu by remember { mutableStateOf("Mantenir pes") }
    var nomEdit by remember { mutableStateOf(nom) }
    var emailEdit by remember { mutableStateOf(email) }
    var dataNaixementEdit by remember { mutableStateOf(dataNaixement) }
    var genereEdit by remember { mutableStateOf(genere) }
    var pesEdit by remember { mutableStateOf(pes.toString()) }
    var alturaEdit by remember { mutableStateOf(altura.toString()) }
    var objectiuEdit by remember { mutableStateOf(objectiu) }

    var foto by remember { mutableStateOf<Uri?>(null) }
    var fotoEdit by remember { mutableStateOf<Uri?>(null) }

    BackHandler(enabled = editant) { editant = false }

    val items = listOf(BottomNavItem.Training, BottomNavItem.Tracking, BottomNavItem.Profile)

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        bottomBar = {
            NavigationBar {
                val entry by navController.currentBackStackEntryAsState()
                val currentRoute = entry?.destination?.route
                items.forEach { item ->
                    NavigationBarItem(
                        icon = { Icon(item.icon, contentDescription = item.title) },
                        label = { Text(item.title) },
                        selected = currentRoute == item.route,
                        onClick = {
                            if (currentRoute != item.route) {
                                navController.navigate(item.route) {
                                    popUpTo(navController.graph.startDestinationId) { saveState = true }
                                    launchSingleTop = true
                                    restoreState = true
                                }
                            }
                        }
                    )
                }
            }
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = BottomNavItem.Profile.route,
            modifier = Modifier.padding(innerPadding)
        ) {
            composable(BottomNavItem.Training.route) {
                TrainingScreen()
            }
            composable(BottomNavItem.Tracking.route) {
                WeightTrackingScreen(
                    pes = pes.toDouble(),
                    pesObjectiu = pesObjectiu,
                    alçada = altura
                )
            }
            composable(BottomNavItem.Profile.route) {
                FitnessAppTheme(darkTheme = false, dynamicColor = false) {
                    Surface(modifier = Modifier.fillMaxSize(), color = Color(0xFFFAFAFA)) {
                        if (editant) {
                            EditProfileScreen(
                                nom = nomEdit,
                                onNomChange = { nomEdit = it },
                                email = emailEdit,
                                onEmailChange = { emailEdit = it },
                                dataNaixament = dataNaixementEdit,
                                onNaixamentChange = { dataNaixementEdit = it },
                                genere = genereEdit,
                                onGenreChange = { genereEdit = it },
                                onEditar = { editant = false },
                                pes = pesEdit,
                                onPesChange = { pesEdit = it },
                                altura = alturaEdit,
                                onAlturaChange = { alturaEdit = it },
                                foto = fotoEdit,
                                onFotoChange = { fotoEdit = it },
                                objectiu = objectiuEdit,
                                onObjectiuChange = { objectiuEdit = it },
                                onGuardar = {
                                    nom = nomEdit
                                    email = emailEdit
                                    dataNaixement = dataNaixementEdit
                                    genere = genereEdit
                                    pes = pesEdit.toIntOrNull() ?: pes
                                    altura = alturaEdit.toIntOrNull() ?: altura
                                    foto = fotoEdit
                                    objectiu = objectiuEdit
                                    editant = false
                                },
                                onCancelar = { editant = false }
                            )
                        } else {
                            ProfileScreen(
                                nom = nom,
                                email = email,
                                dataNaixament = dataNaixement,
                                generes = genere,
                                onEditar = {
                                    fotoEdit = foto
                                    nomEdit = nom
                                    emailEdit = email
                                    dataNaixementEdit = dataNaixement
                                    genereEdit = genere
                                    pesEdit = pes.toString()
                                    alturaEdit = altura.toString()
                                    objectiuEdit = objectiu
                                    editant = true
                                },
                                pes = pes,
                                altura = altura,
                                objectiu = objectiu,
                                foto = foto
                            )
                        }
                    }
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun FitnessAppPreview() {
    FitnessAppTheme {
        FitnessApp()
    }
}
