package org.insbaixcamp.fitnessapp

import android.os.Bundle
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
                if (editant) {
                    EditProfileScreen(
                        nom = nom,
                        onNomChange = { nom = it },
                        email = email,
                        onEmailChange = { email = it },
                        dataNaixament = dataNaixement,
                        onNaixamentChange = { dataNaixement = it },
                        genere = genere,
                        onGenreChange = { genere = it },
                        onEditar = { editant = false },
                        pes = pes,
                        onPesChange = { pes = it.toIntOrNull() ?: 0 },
                        altura = altura,
                        onAlturaChange = { altura = it.toIntOrNull() ?: 0 }
                    )
                } else {
                    ProfileScreen(
                        nom = nom,
                        email = email,
                        dataNaixament = dataNaixement,
                        generes = genere,
                        onEditar = { editant = true },
                        pes = pes,
                        altura = altura
                    )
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
