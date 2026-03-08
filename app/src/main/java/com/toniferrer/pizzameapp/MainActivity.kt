package com.toniferrer.pizzameapp

import android.os.Bundle
import android.util.Log
import android.widget.Space
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.toniferrer.pizzameapp.ui.theme.PizzaMeAppTheme
import kotlin.inc

private const val TAG = "MainActivity"
class MainActivity : ComponentActivity() {
    private val lifecycleViewModel: LifecycleViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        lifecycleViewModel.addEvent("onCreate")
        Log.d(TAG, "onCreate Called")
        setContent {
            PizzaMeAppTheme {
                var pasoState by remember { mutableIntStateOf(1)}
                var nombreState by remember { mutableStateOf("") }
                var cantidadState by remember { mutableFloatStateOf(0f) }
                var tipoState by remember { mutableStateOf("Margarita") }

                Scaffold(modifier = Modifier.fillMaxWidth()) { innerPadding ->
                    Column {
                        Row {
                            when (pasoState){
                             1 ->
                                NombreClient(
                                    nombre = nombreState,
                                    modifier = Modifier.padding(innerPadding),
                                    onNext = {pasoState++},
                                    nombreChange = { nombreState = it}
                                )
                             2 ->
                                CantidadPizzes(
                                    cantidad = cantidadState,
                                    modifier = Modifier.padding(innerPadding),
                                    onNext = {pasoState++},
                                    cantidadChange = { cantidadState = it }
                                )
                             3 ->
                                 TiposPizza(
                                     tipo = tipoState,
                                     modifier = Modifier.padding(innerPadding),
                                     onNext = {pasoState++},
                                     tipoChange = { tipoState = it}
                                 )
                             4 ->
                                Resumen(
                                    nombre = nombreState,
                                    cantidad = cantidadState,
                                    tipo = tipoState,
                                    modifier = Modifier.padding(innerPadding),
                                    onNext = {pasoState = 1}
                                )
                            }
                        }
                        Row {
                            LifecycleLogPanel(lifecycleViewModel)
                        }
                    }
                }
            }
        }
    }

    override fun onStart() {
        super.onStart()
        lifecycleViewModel.addEvent("onStart")
        Log.d(TAG, "onStart Called")
    }

    override fun onResume() {
        super.onResume()
        lifecycleViewModel.addEvent("onResume")
        Log.d(TAG, "onResume Called")
    }

    override fun onRestart() {
        super.onRestart()
        lifecycleViewModel.addEvent("onRestart")
        Log.d(TAG, "onRestart Called")
    }

    override fun onPause() {
        super.onPause()
        lifecycleViewModel.addEvent("onPause")
        Log.d(TAG, "onPause Called")
    }

    override fun onStop() {
        super.onStop()
        lifecycleViewModel.addEvent("onStop")
        Log.d(TAG, "onStop Called")
    }

    override fun onDestroy() {
        super.onDestroy()
        lifecycleViewModel.addEvent("onDestroy")
        Log.d(TAG, "onDestroy Called")
    }
    }

@Composable
fun NombreClient(
    nombre: String,
    nombreChange: (String) -> Unit,
    modifier: Modifier = Modifier,
    onNext: () -> Unit)
{
    Column {
        Text(
            text = "Bienvenido vamos a empezar con tu pedido",
            modifier = modifier
        )
        TextField(
            value = nombre,
            onValueChange = nombreChange,
            label = { Text("Nombre del cliente") },
            placeholder = { Text("Ej. Juan") },
            singleLine = true,
        )
        Button(onClick = { if(!nombre.isEmpty()){onNext() } }) {
            Text("Siguiente")
        }
    }
}

@Composable
fun CantidadPizzes(
    cantidad: Float,
    cantidadChange: (Float) -> Unit,
    modifier: Modifier = Modifier,
    onNext: () -> Unit)
{
    Column {
        Text(
            text = "Cantidad de pizzas",
            textAlign = TextAlign.Center,
            modifier = modifier
        )
        Text(
            text = "${cantidad.toInt()} pizzas",
            textAlign = TextAlign.Center,
            modifier = modifier
        )
        Slider(
            value = cantidad as Float,
            onValueChange = cantidadChange,
            valueRange = 0f..10f,
            steps = 8,
            enabled = true,
            colors = SliderDefaults.colors()
        )
        Button(onClick = { if(cantidad>0){onNext()} }) {
            Text("Siguiente")
        }
    }
}

@Composable
fun TiposPizza(
    tipo: String,
    tipoChange: (String) -> Unit,
    modifier: Modifier = Modifier,
    onNext: () -> Unit)
{
    val tipoList = listOf("Margarita", "4 quesos", "Vegetal", "Barbacoa")
    Column {
        Text(
            text = "Selecciona el tipo de pizza",
            modifier = modifier
        )
        tipoList.forEach { tipos ->
            Row {
                RadioButton(
                    selected = (tipo == tipos),
                    onClick = {tipoChange(tipos)},
                )
                Text(
                    text = tipos
                )
            }
        }
        Button(onClick = { if(!tipo.isEmpty()){onNext()} }) {
            Text("Siguiente")
        }
    }
}

@Composable
fun Resumen(
    nombre: String,
    cantidad: Number,
    tipo: String,
    modifier: Modifier = Modifier,
    onNext: () -> Unit)
{
    Column {
        Text(
            text = "Resumen del pedido: ",
            modifier = modifier
        )
        Text(
            text = "Nombre: $nombre",
            modifier = modifier
        )
        Text(
            text = "Cantidad: ${cantidad.toInt()}",
            modifier = modifier
        )
        Text(
            text = "Tipo: $tipo",
            modifier = modifier
        )
        Button(onClick = { onNext() }) {
            Text("Reinciar")
        }
    }
}

@Composable
fun LifecycleLogPanel(viewModel: LifecycleViewModel) {
    var contadorNormal = 0
    var contadorRemember by remember { mutableStateOf(0) }
    var contadorSaveable by rememberSaveable { mutableStateOf(0) }

    Column{
        Text("$contadorNormal , $contadorRemember i $contadorSaveable")
        Button(onClick = {
            contadorNormal++
            contadorRemember++
            contadorSaveable++
        }){
            Text("Añadir pizzas")
        }

        Text(text = "Historial Ciclo de Vida")
        Button(
            onClick = { viewModel.clearEvents() }
        ) {
            Text("Reset")
        }

        LazyColumn{
            items(viewModel.eventList) { event ->
                Text(text = "• $event")
            }
        }
    }
}