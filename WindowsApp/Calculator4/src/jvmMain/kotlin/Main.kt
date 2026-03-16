import androidx.compose.foundation.layout.*
import androidx.compose.material.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application
import kotlin.math.*
import FaultCurrentCalculator

fun main() = application {
    Window(onCloseRequest = ::exitApplication, title = "Electrical Calculators") {
        App()
    }
}

@Composable
fun App() {

    var tabIndex by remember { mutableStateOf(0) }

    val tabs = listOf(
        "Калькулятор кабелю",
        "Струм короткого замикання",
        "КЗ 110/10 кВ"
    )

    Column {

        TabRow(selectedTabIndex = tabIndex) {
            tabs.forEachIndexed { index, title ->
                Tab(
                    selected = tabIndex == index,
                    onClick = { tabIndex = index },
                    text = { Text(title) }
                )
            }
        }

        when(tabIndex) {
            0 -> CableCalculatorUI()
            1 -> FaultCurrentUI()
            2 -> ShortCircuitUI()
        }
    }
}

