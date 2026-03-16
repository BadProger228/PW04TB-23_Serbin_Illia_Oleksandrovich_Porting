import androidx.compose.foundation.layout.*
import androidx.compose.material.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp


@Composable
fun FaultCurrentUI() {

    var I by remember { mutableStateOf("") }
    var t by remember { mutableStateOf("") }
    var S by remember { mutableStateOf("") }
    var Tins by remember { mutableStateOf("") }

    var result by remember { mutableStateOf("") }

    Column(Modifier.padding(20.dp)) {

        OutlinedTextField(I,{I=it},label={Text("I (A)")})
        OutlinedTextField(t,{t=it},label={Text("t (s)")})
        OutlinedTextField(S,{S=it},label={Text("S (мм²)")})
        OutlinedTextField(Tins,{Tins=it},label={Text("Tins (°C)")})

        Spacer(Modifier.height(10.dp))

        Button(onClick = {

            try {

                val calc = FaultCurrentCalculator(
                    I = I.toDouble(),
                    t = t.toDouble(),
                    S = S.toDouble(),
                    Tins = Tins.toDouble()
                )

                result = calc.calculate()

            } catch (e:Exception){
                result = "Помилка введення"
            }

        }) {
            Text("Розрахувати")
        }

        Spacer(Modifier.height(10.dp))

        Text(result)

    }
}