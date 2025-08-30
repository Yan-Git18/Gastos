package com.gastos

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.gastos.ui.theme.GastosTheme

class Transaccion(
    val titulo: String,
    val fecha: String,
    val monto: String,
    val tipo: String
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            GastosTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    val operaciones = listOf(
                        Transaccion("Pago de Almuerzo", "20/08/2025", "S/ 25.00", "Egreso"),
                        Transaccion("Compra de Ropa", "23/08/2025", "S/ 350.00", "Egreso"),
                        Transaccion("Salario", "28/08/2025", "S/ 3500.00", "Ingreso"),
                        Transaccion("Me pago Yan", "28/08/2025", "S/ 50.00", "Ingreso"),
                        Transaccion("Compra de una TV", "28/08/2025", "S/ 1500.00", "Egreso")
                    )

                    LazyColumn (
                        modifier = Modifier
                            .padding(innerPadding)
                            .padding(16.dp)
                            .fillMaxSize(),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ){
                        items(operaciones){tx ->
                            Card(
                                modifier = Modifier.fillMaxWidth(),
                                shape = RectangleShape,
                                colors = CardDefaults.cardColors(contentColor = Color.White),

                                elevation = CardDefaults.cardElevation(defaultElevation = 5.dp)
                            ){
                                Column(
                                    modifier = Modifier.padding(10.dp)) {
                                    Text(text = tx.titulo, fontSize = 16.sp, color = Color.Black)
                                    Spacer(modifier = Modifier.height(5.dp))
                                    Row(
                                        modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween,
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Text(text = tx.fecha, fontSize = 14.sp, color = Color.Gray)

                                        val colorMonto = if (tx.tipo == "Ingreso") Color(0xFF009A66) else Color(0XFFA51515)

                                        Text(text = tx.monto, fontSize = 16.sp, color = colorMonto)
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
