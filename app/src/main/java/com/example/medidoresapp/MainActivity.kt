package com.example.medidoresapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.*
import com.example.medidoresapp.database.MedicionDatabase
import com.example.medidoresapp.repository.MedicionRepository
import com.example.medidoresapp.viewmodel.MedicionViewModel
import com.example.medidoresapp.ui.theme.MedidoresAppTheme
import androidx.compose.ui.res.painterResource
import com.example.medidoresapp.R
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import androidx.compose.ui.res.stringResource


// --- Fábrica para el ViewModel ---
class MedicionViewModelFactory(private val repository: MedicionRepository) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(MedicionViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return MedicionViewModel(repository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // 1.- Inicializar la base de datos y el repositorio
        val database = MedicionDatabase.getDatabase(this)
        val repository = MedicionRepository(database.medicionDao())
        val factory = MedicionViewModelFactory(repository)

        setContent {
            MedidoresAppTheme {
                Surface(modifier = Modifier.fillMaxSize(), color = MaterialTheme.colorScheme.background) {
                    // 2️.- Crear el ViewModel con la fábrica
                    val viewModel: MedicionViewModel = viewModel(factory = factory)

                    // 3.- Configurar el sistema de navegación
                    val navController = rememberNavController()

                    NavHost(navController = navController, startDestination = "listado") {
                        composable("listado") {
                            ListaMedicionesScreen(
                                viewModel = viewModel,
                                onNavigateToForm = { navController.navigate("formulario") }
                            )
                        }
                        composable("formulario") {
                            FormularioMedicionScreen(
                                viewModel = viewModel,
                                onNavigateBack = { navController.popBackStack() }
                            )
                        }
                    }
                }
            }
        }
    }
}

// --- Pantalla A: Listado de Mediciones ---
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ListaMedicionesScreen(viewModel: MedicionViewModel, onNavigateToForm: () -> Unit) {
    val listaMediciones by viewModel.mediciones.collectAsState(initial = emptyList())

    Scaffold(
        topBar = { TopAppBar(title = { Text(stringResource(R.string.titulo_listado)) }) }, // ✅ recurso
        floatingActionButton = {
            FloatingActionButton(onClick = onNavigateToForm) {
                Text("+", style = MaterialTheme.typography.headlineSmall)
            }
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
                .padding(16.dp)
        ) {
            items(listaMediciones) { medicion ->
                Card(modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp)) {
                    Row(
                        modifier = Modifier.padding(16.dp).fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Row {
                            // 👇 Íconos según tipo de medidor
                            when (medicion.tipoMedidor) {
                                "Agua" -> Icon(painterResource(R.drawable.ic_agua), contentDescription = stringResource(R.string.tipo_agua))
                                "Luz" -> Icon(painterResource(R.drawable.ic_luz), contentDescription = stringResource(R.string.tipo_luz))
                                "Gas" -> Icon(painterResource(R.drawable.ic_gas), contentDescription = stringResource(R.string.tipo_gas))
                            }
                            Spacer(modifier = Modifier.width(8.dp))
                            Column {
                                Text(medicion.nombreMedidor, style = MaterialTheme.typography.titleMedium)
                                Text("${stringResource(R.string.lbl_tipo)}: ${medicion.tipoMedidor} | ${stringResource(R.string.lbl_valor)}: ${medicion.valorMedicion}")
                                Text("${stringResource(R.string.lbl_fecha)}: ${medicion.fechaRegistro}")  //

                            }
                        }
                        IconButton(onClick = { viewModel.borrarMedicion(medicion) }) {
                            Text("❌")
                        }
                    }
                }
            }
        }
    }
}

// --- Pantalla  B: Formulario de REGISTRO ---
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FormularioMedicionScreen(viewModel: MedicionViewModel, onNavigateBack: () -> Unit) {
    var nombre by remember { mutableStateOf("") }
    var valor by remember { mutableStateOf("") }
    var tipo by remember { mutableStateOf("Agua") }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(stringResource(R.string.titulo_formulario)) },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) { Text("←") }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .padding(16.dp)
                .fillMaxSize()
        ) {
            OutlinedTextField(
                value = nombre,
                onValueChange = { nombre = it },
                label = { Text(stringResource(R.string.lbl_nombre_medidor)) }, // ✅ recurso
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(8.dp))

            OutlinedTextField(
                value = valor,
                onValueChange = { valor = it },
                label = { Text(stringResource(R.string.lbl_valor_medicion)) }, // ✅ recurso
                modifier = Modifier.fillMaxWidth()
            )

            Row(
                modifier = Modifier.fillMaxWidth().padding(vertical = 16.dp),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                Button(onClick = { tipo = "Agua" },
                    colors = if (tipo == "Agua") ButtonDefaults.buttonColors() else ButtonDefaults.filledTonalButtonColors()
                ) { Text(stringResource(R.string.tipo_agua)) }

                Button(onClick = { tipo = "Luz" },
                    colors = if (tipo == "Luz") ButtonDefaults.buttonColors() else ButtonDefaults.filledTonalButtonColors()
                ) { Text(stringResource(R.string.tipo_luz)) }

                Button(onClick = { tipo = "Gas" },
                    colors = if (tipo == "Gas") ButtonDefaults.buttonColors() else ButtonDefaults.filledTonalButtonColors()
                ) { Text(stringResource(R.string.tipo_gas)) }
            }

            Button(
                onClick = {
                    if (nombre.isNotBlank() && valor.isNotBlank()) {
                        val fechaActual = SimpleDateFormat("dd/MM/yyyy", Locale.getDefault()).format(Date())
                        viewModel.agregarMedicion(
                            nombre,
                            valor.toIntOrNull() ?: 0,
                            fechaActual,
                            tipo
                        )
                        onNavigateBack()
                    }
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(stringResource(R.string.btn_guardar))  // <--- Nuevo botón dinámico
            }
        }
    }
}
