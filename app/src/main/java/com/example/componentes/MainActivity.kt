package com.example.componentes

import android.R.attr.*
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.*
import androidx.compose.foundation.lazy.grid.*
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.*
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.*
import androidx.constraintlayout.widget.ConstraintLayout
import com.example.componentes.ui.theme.ComponentesTheme
import kotlinx.coroutines.NonDisposableHandle.parent
import androidx.constraintlayout.compose.ConstraintLayout
import com.google.accompanist.flowlayout.FlowColumn
import com.google.accompanist.flowlayout.FlowRow



class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            DemoLazyColumn()
        }
    }
}

@Composable
fun ComponentDemo(title: String, description: String, content: @Composable () -> Unit) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = Color(0xFFF5F5F5))
    ) {
        Column(modifier = Modifier.padding(50.dp)) {
            Text(title, fontWeight = FontWeight.Bold)
            Spacer(modifier = Modifier.height(8.dp))
            Text(description, color = Color.Gray)
            Spacer(modifier = Modifier.height(8.dp))
            content()
        }
    }
}

@Composable
fun DemoLazyColumn() {
    ComponentDemo(
        "LazyColumn",
        "Lista vertical que carga elementos de manera eficiente"
    ) {
        LazyColumn(modifier = Modifier.height(100.dp)) {
            items(5) { index ->
                Text("Elemento $index", modifier = Modifier.padding(4.dp))
            }
        }
    }
}

@Composable
fun DemoLazyRow() {
    ComponentDemo(
        "LazyRow",
        "Lista horizontal que carga elementos de manera eficiente"
    ) {
        LazyRow {
            items(8) { index ->
                Card(modifier = Modifier.size(50.dp).padding(4.dp)) {
                    Box(contentAlignment = Alignment.Center) {
                        Text("$index")
                    }
                }
            }
        }
    }
}

@Composable
fun DemoGrid() {
    ComponentDemo(
        "Grid",
        "Cuadrícula de elementos en filas y columnas"
    ) {
        LazyVerticalGrid(
            columns = GridCells.Fixed(3),
            modifier = Modifier.height(100.dp)
        ) {
            items(9) { index ->
                Card(modifier = Modifier.padding(2.dp)) {
                    Box(
                        modifier = Modifier
                            .aspectRatio(1f)
                            .padding(8.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Text("$index")
                    }
                }
            }
        }
    }
}

@Composable
fun DemoConstraintLayout() {
    ComponentDemo(
        "ConstraintLayout",
        "Permite organizar elementos con restricciones flexibles"
    ) {
        ConstraintLayout(
            modifier = Modifier
                .fillMaxWidth()
                .height(120.dp)
        ) {
            val (text1, text2) = createRefs()

            Text("Arriba", modifier = Modifier.constrainAs(text1) {
                top.linkTo(parent.top)
                start.linkTo(parent.start)
            })

            Text("Abajo", modifier = Modifier.constrainAs(text2) {
                bottom.linkTo(parent.bottom)
                end.linkTo(parent.end)
            })
        }
    }
}


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DemoScaffold() {
    ComponentDemo(
        "Scaffold",
        "Estructura básica de una pantalla con barra superior y botón flotante"
    ) {
        Card(modifier = Modifier.height(150.dp)) {
            Scaffold(
                topBar = {
                    TopAppBar(title = { Text("Mi App") })
                },
                floatingActionButton = {
                    FloatingActionButton(onClick = {}) {
                        Icon(Icons.Default.Add, contentDescription = null)
                    }
                }
            ) { paddingValues ->
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(paddingValues),
                    contentAlignment = Alignment.Center
                ) {
                    Text("Contenido de la pantalla")
                }
            }
        }
    }
}

@Composable
fun DemoSurface() {
    ComponentDemo(
        "Surface",
        "Contenedor con fondo y elevación"
    ) {
        Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
            Surface(
                modifier = Modifier.size(80.dp),
                color = Color.Blue.copy(alpha = 0.2f),
                shape = RoundedCornerShape(8.dp)
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Text("Surface")
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DemoChip() {
    ComponentDemo(
        "Chip",
        "Botones pequeños para filtros o acciones"
    ) {
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            FilterChip(
                onClick = {},
                label = { Text("Filter") },
                selected = true
            )
            AssistChip(
                onClick = {},
                label = { Text("Assist") }
            )
        }
    }
}


@Composable
fun DemoBackdropScaffold() {
    var showBackdrop by remember { mutableStateOf(false) }

    ComponentDemo(
        "BackdropScaffold",
        "Dos capas: frontal y trasera"
    ) {
        Column {
            // Botón para mostrar/ocultar
            Button(
                onClick = { showBackdrop = !showBackdrop },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(if (showBackdrop) "Ocultar Backdrop" else "Mostrar Backdrop")
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Simulación simple del backdrop
            if (showBackdrop) {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(containerColor = Color.Blue.copy(alpha = 0.1f))
                ) {
                    Text(
                        "Contenido del Backdrop",
                        modifier = Modifier.padding(16.dp),
                        fontSize = 18.sp
                    )
                }
            } else {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    elevation = CardDefaults.cardElevation(8.dp)
                ) {
                    Text(
                        "Contenido Principal",
                        modifier = Modifier.padding(16.dp),
                        fontSize = 18.sp
                    )
                }
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun DemoFlowRow() {
    ComponentDemo(
        "FlowRow",
        "Distribuye elementos en filas automáticas"
    ) {
        FlowRow(
            modifier = Modifier.fillMaxWidth(),
            mainAxisSpacing = 8.dp,
            crossAxisSpacing = 8.dp
        ) {
            repeat(6) { Text("Item $it") }
        }
    }
}

@Composable
fun DemoFlowColumn() {
    ComponentDemo(
        "FlowColumn",
        "Distribuye elementos en columnas automáticas"
    ) {
        FlowColumn(
            modifier = Modifier.height(150.dp),
            mainAxisSpacing = 8.dp,
            crossAxisSpacing = 8.dp
        ) {
            repeat(6) { Text("Item $it") }
        }
    }
}

@Composable
fun DemoAlertDialog() {
    var showDialog by remember { mutableStateOf(false) }

    ComponentDemo(
        "AlertDialog",
        "Ventana emergente para confirmaciones"
    ) {
        Button(onClick = { showDialog = true }) {
            Text("Mostrar Dialog")
        }

        if (showDialog) {
            AlertDialog(
                onDismissRequest = { showDialog = false },
                title = { Text("Confirmación") },
                text = { Text("¿Estás seguro?") },
                confirmButton = {
                    TextButton(onClick = { showDialog = false }) {
                        Text("Sí")
                    }
                },
                dismissButton = {
                    TextButton(onClick = { showDialog = false }) {
                        Text("No")
                    }
                }
            )
        }
    }
}

@Composable
fun DemoCard() {
    ComponentDemo(
        "Card",
        "Contenedor con bordes redondeados y sombra"
    ) {
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            Card {
                Text("Card Normal", modifier = Modifier.padding(16.dp))
            }
            ElevatedCard {
                Text("Card Elevado", modifier = Modifier.padding(16.dp))
            }
        }
    }
}

@Composable
fun DemoCheckbox() {
    ComponentDemo(
        "Checkbox",
        "Casilla de verificación para seleccionar múltiples opciones"
    ) {
        var checked1 by remember { mutableStateOf(true) }
        var checked2 by remember { mutableStateOf(false) }

        Column {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Checkbox(
                    checked = checked1,
                    onCheckedChange = { checked1 = it }
                )
                Text("Opción 1")
            }
            Row(verticalAlignment = Alignment.CenterVertically) {
                Checkbox(
                    checked = checked2,
                    onCheckedChange = { checked2 = it }
                )
                Text("Opción 2")
            }
        }
    }
}

@Composable
fun DemoFloatingActionButton() {
    ComponentDemo(
        "FloatingActionButton",
        "Botón circular flotante para la acción principal"
    ) {
        Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
            FloatingActionButton(onClick = {}) {
                Icon(Icons.Default.Add, contentDescription = null)
            }
            FloatingActionButton(onClick = {}) {
                Icon(Icons.Default.Edit, contentDescription = null)
            }
        }
    }
}

@Composable
fun DemoIcon() {
    ComponentDemo(
        "Icon",
        "Iconos con diferentes tamaños y colores"
    ) {
        Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
            Icon(Icons.Default.Home, contentDescription = null, tint = Color.Blue)
            Icon(Icons.Default.Favorite, contentDescription = null, tint = Color.Red, modifier = Modifier.size(32.dp))
            Icon(Icons.Default.Star, contentDescription = null, tint = Color.Black, modifier = Modifier.size(40.dp))
        }
    }
}

@Composable
fun DemoImage() {
    ComponentDemo(
        "Image",
        "Muestra imágenes en pantalla"
    ) {
        Image(
            painter = painterResource(id = R.drawable.ic_launcher_foreground),
            contentDescription = "Imagen demo",
            modifier = Modifier.size(80.dp)
        )
    }
}


@Composable
fun DemoProgressBar() {
    ComponentDemo(
        "ProgressBar",
        "Barras de progreso lineales y circulares"
    ) {
        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            LinearProgressIndicator(
                progress = { 0.7f },
                modifier = Modifier.fillMaxWidth()
            )
            CircularProgressIndicator(progress = { 0.7f })
        }
    }
}

@Composable
fun DemoRadioButton() {
    ComponentDemo(
        "RadioButton",
        "Botones para seleccionar una sola opción"
    ) {
        var selectedOption by remember { mutableStateOf(0) }
        val options = listOf("Opción A", "Opción B")

        Column {
            options.forEachIndexed { index, option ->
                Row(verticalAlignment = Alignment.CenterVertically) {
                    RadioButton(
                        selected = selectedOption == index,
                        onClick = { selectedOption = index }
                    )
                    Text(option)
                }
            }
        }
    }
}

@Composable
fun DemoSlider() {
    ComponentDemo(
        "Slider",
        "Control deslizante para seleccionar valores"
    ) {
        var sliderValue by remember { mutableStateOf(50f) }

        Column {
            Text("Valor: ${sliderValue.toInt()}")
            Slider(
                value = sliderValue,
                onValueChange = { sliderValue = it },
                valueRange = 0f..100f
            )
        }
    }
}

@Composable
fun DemoSpacer() {
    ComponentDemo(
        "Spacer",
        "Agrega espacio vacío entre elementos"
    ) {
        Column {
            Text("Texto arriba")
            Spacer(modifier = Modifier.height(20.dp))
            Text("Texto abajo")
        }
    }
}

@Composable
fun DemoSwitch() {
    ComponentDemo(
        "Switch",
        "Interruptor para activar/desactivar"
    ) {
        var isChecked by remember { mutableStateOf(false) }

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text("Activar notificaciones")
            Switch(
                checked = isChecked,
                onCheckedChange = { isChecked = it }
            )
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DemoTopAppBar() {
    ComponentDemo(
        "TopAppBar",
        "Barra superior de la aplicación"
    ) {
        TopAppBar(
            title = { Text("Mi Aplicación") },
            navigationIcon = {
                IconButton(onClick = {}) {
                    Icon(Icons.Default.Menu, contentDescription = null)
                }
            },
            actions = {
                IconButton(onClick = {}) {
                    Icon(Icons.Default.Search, contentDescription = null)
                }
            }
        )
    }
}

@Composable
fun DemoBottomNavigation() {
    ComponentDemo(
        "NavigationBar",
        "Navegación en la parte inferior"
    ) {
        var selectedItem by remember { mutableStateOf(0) }
        val items = listOf("Inicio", "Buscar", "Perfil")
        val icons = listOf(Icons.Default.Home, Icons.Default.Search, Icons.Default.Person)

        NavigationBar {
            items.forEachIndexed { index, item ->
                NavigationBarItem(
                    icon = { Icon(icons[index], contentDescription = null) },
                    label = { Text(item) },
                    selected = selectedItem == index,
                    onClick = { selectedItem = index }
                )
            }
        }
    }
}

@Composable
fun DemoDialog() {
    var showDialog by remember { mutableStateOf(false) }

    ComponentDemo(
        "Dialog",
        "Ventana personalizada"
    ) {
        Button(onClick = { showDialog = true }) {
            Text("Abrir Dialog")
        }

        if (showDialog) {
            Dialog(onDismissRequest = { showDialog = false }) {
                Card {
                    Column(modifier = Modifier.padding(24.dp)) {
                        Text("Dialog Personalizado")
                        Spacer(modifier = Modifier.height(16.dp))
                        Button(
                            onClick = { showDialog = false },
                            modifier = Modifier.align(Alignment.End)
                        ) {
                            Text("Cerrar")
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun DemoDivider() {
    ComponentDemo(
        "Divider",
        "Líneas separadoras"
    ) {
        Column {
            Text("Contenido superior")
            HorizontalDivider(modifier = Modifier.padding(vertical = 8.dp))
            Text("Contenido inferior")
        }
    }
}

@Composable
fun DemoDropdownMenu() {
    ComponentDemo(
        "DropdownMenu",
        "Menú desplegable con opciones"
    ) {
        var expanded by remember { mutableStateOf(false) }

        Box {
            Button(onClick = { expanded = true }) {
                Text("Mostrar menú")
            }
            DropdownMenu(
                expanded = expanded,
                onDismissRequest = { expanded = false }
            ) {
                DropdownMenuItem(text = { Text("Opción 1") }, onClick = { expanded = false })
                DropdownMenuItem(text = { Text("Opción 2") }, onClick = { expanded = false })
            }
        }
    }
}

@Composable
fun DemoLazyVerticalGrid() {
    ComponentDemo(
        "LazyVerticalGrid",
        "Lista en cuadrícula que carga elementos eficientemente"
    ) {
        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            modifier = Modifier.height(150.dp)
        ) {
            items(6) { index ->
                Text("Item $index", modifier = Modifier.padding(8.dp))
            }
        }
    }
}

@Composable
fun DemoNavigationRail() {
    ComponentDemo(
        "NavigationRail",
        "Barra lateral de navegación"
    ) {
        NavigationRail {
            NavigationRailItem(
                selected = true,
                onClick = { },
                icon = { Icon(Icons.Default.Home, contentDescription = "Home") }
            )
            NavigationRailItem(
                selected = false,
                onClick = { },
                icon = { Icon(Icons.Default.Settings, contentDescription = "Settings") }
            )
        }
    }
}

@Composable
fun DemoOutlinedTextField() {
    ComponentDemo(
        "OutlinedTextField",
        "Campo de texto con borde"
    ) {
        var text by remember { mutableStateOf("") }

        OutlinedTextField(
            value = text,
            onValueChange = { text = it },
            label = { Text("Escribe aquí") },
            leadingIcon = {
                Icon(Icons.Default.Person, contentDescription = null)
            }
        )
    }
}

@OptIn(ExperimentalFoundationApi::class)
@Composable
fun DemoPager() {
    ComponentDemo(
        "Pager",
        "Navega entre páginas deslizando"
    ) {
        val pagerState = rememberPagerState(pageCount = { 3 })

        HorizontalPager(state = pagerState, modifier = Modifier.height(120.dp)) { page ->
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(8.dp),
                contentAlignment = Alignment.Center
            ) {
                Text("Página $page")
            }
        }
    }
}

@Composable
fun DemoSnackbar() {
    var showSnackbar by remember { mutableStateOf(false) }

    ComponentDemo(
        "Snackbar",
        "Mensaje temporal en la parte inferior"
    ) {
        Button(onClick = { showSnackbar = true }) {
            Text("Mostrar Mensaje")
        }

        if (showSnackbar) {
            Snackbar(
                action = {
                    TextButton(onClick = { showSnackbar = false }) {
                        Text("OK")
                    }
                }
            ) {
                Text("¡Acción completada!")
            }
        }
    }
}

@Composable
fun DemoTabRow() {
    ComponentDemo(
        "TabRow",
        "Pestañas para navegar entre secciones"
    ) {
        var selectedTab by remember { mutableStateOf(0) }
        val tabs = listOf("Tab 1", "Tab 2", "Tab 3")

        Column {
            TabRow(selectedTabIndex = selectedTab) {
                tabs.forEachIndexed { index, title ->
                    Tab(
                        selected = selectedTab == index,
                        onClick = { selectedTab = index },
                        text = { Text(title) }
                    )
                }
            }

            Box(
                modifier = Modifier
                    .height(60.dp)
                    .fillMaxWidth()
                    .background(Color.Gray.copy(alpha = 0.1f)),
                contentAlignment = Alignment.Center
            ) {
                Text("Contenido de ${tabs[selectedTab]}")
            }
        }
    }
}


@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    ComponentesTheme {
        DemoTabRow()
    }
}