import androidx.compose.foundation.layout.*
import androidx.compose.material.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun CableCalculatorUI() {

    var I by remember { mutableStateOf("") }
    var t by remember { mutableStateOf("") }
    var S by remember { mutableStateOf("") }
    var Tins by remember { mutableStateOf("") }
    var finalTemp by remember { mutableStateOf("") }
    var Idyn by remember { mutableStateOf("") }

    var selectedWire by remember { mutableStateOf(TypeOfWire.Copper) }
    var selectedIsolation by remember { mutableStateOf(Isolation.NoIsolate) }

    var result by remember { mutableStateOf("") }

    Column(Modifier.padding(20.dp)) {

        Text("Розрахунок кабелю", style = MaterialTheme.typography.h6)

        Spacer(Modifier.height(10.dp))

        Text("Матеріал проводу")

        Row {
            RadioButton(
                selected = selectedWire == TypeOfWire.Copper,
                onClick = { selectedWire = TypeOfWire.Copper }
            )
            Text("Мідний")

            Spacer(Modifier.width(20.dp))

            RadioButton(
                selected = selectedWire == TypeOfWire.Aluminium,
                onClick = { selectedWire = TypeOfWire.Aluminium }
            )
            Text("Алюмінієвий")
        }

        Spacer(Modifier.height(10.dp))

        Text("Тип ізоляції")

        Column {

            Row {
                RadioButton(
                    selected = selectedIsolation == Isolation.NoIsolate,
                    onClick = { selectedIsolation = Isolation.NoIsolate }
                )
                Text("Без ізоляції")
            }

            Row {
                RadioButton(
                    selected = selectedIsolation == Isolation.Paper,
                    onClick = { selectedIsolation = Isolation.Paper }
                )
                Text("Паперова")
            }

            Row {
                RadioButton(
                    selected = selectedIsolation == Isolation.RubberOrPlastic,
                    onClick = { selectedIsolation = Isolation.RubberOrPlastic }
                )
                Text("Гума / Пластик")
            }
        }

        Spacer(Modifier.height(10.dp))

        OutlinedTextField(I,{I=it},label={Text("I (A)")})
        OutlinedTextField(t,{t=it},label={Text("t (s)")})
        OutlinedTextField(S,{S=it},label={Text("S (мм²)")})
        OutlinedTextField(Tins,{Tins=it},label={Text("Tins (°C)")})
        OutlinedTextField(finalTemp,{finalTemp=it},label={Text("Кінцева температура (°C)")})
        OutlinedTextField(Idyn,{Idyn=it},label={Text("Idyn (A)")})

        Spacer(Modifier.height(15.dp))

        Button(onClick = {

            try {

                val calc = FaultCurrentCalculator(
                    wire = selectedWire,
                    typeIsolation = selectedIsolation,
                    I = I.toDouble(),
                    t = t.toDouble(),
                    S = S.toDouble(),
                    Tins = Tins.toDouble(),
                    finalTempC = finalTemp.toInt(),
                    Idyn = Idyn.toDouble()
                )

                result = calc.calculate()

            } catch (e:Exception){
                result = "Помилка введення"
            }

        }) {
            Text("Розрахувати")
        }

        Spacer(Modifier.height(15.dp))

        Text(result)

    }
}