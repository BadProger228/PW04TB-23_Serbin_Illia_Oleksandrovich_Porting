import androidx.compose.foundation.layout.*
import androidx.compose.material.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun ShortCircuitUI(){

    var u by remember { mutableStateOf("") }
    var s by remember { mutableStateOf("") }
    var uk by remember { mutableStateOf("") }
    var r by remember { mutableStateOf("") }
    var ulow by remember { mutableStateOf("") }

    var result by remember { mutableStateOf("") }

    Column(Modifier.padding(20.dp)) {

        OutlinedTextField(u,{u=it},label={Text("Uном (кВ)")})
        OutlinedTextField(s,{s=it},label={Text("Sтр (кВА)")})
        OutlinedTextField(uk,{uk=it},label={Text("Uk (%)")})
        OutlinedTextField(r,{r=it},label={Text("Rактивне (%)")})
        OutlinedTextField(ulow,{ulow=it},label={Text("Uвн (кВ)")})

        Spacer(Modifier.height(10.dp))

        Button(onClick = {

            try {

                val calc = KShortCircuitCalculator(
                    u.toDouble(),
                    s.toDouble(),
                    uk.toDouble(),
                    r.toDouble(),
                    ulow.toDouble()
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