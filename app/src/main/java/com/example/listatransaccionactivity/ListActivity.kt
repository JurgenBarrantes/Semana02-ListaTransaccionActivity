package com.example.listatransaccionactivity

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.listatransaccionactivity.entities.transaccion
import com.example.listatransaccionactivity.ui.theme.ListaTransaccionActivityTheme

class ListActivity: ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val transacciones = listOf(
            transaccion("Pago de sueldo", "2025-08-05", 2599.90),
            transaccion("Pago Alquiler", "2025-06-02", 350.0),
            transaccion("Compra de Biberes", "2025-06-12", -450.18),
            transaccion("Pago de Luz", "2025-07-10", -100.0),
            transaccion("Compra de Celular", "2025-08-05", -2599.90),

            )

        setContent {
            ListaTransaccionActivityTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    LazyColumn(modifier = Modifier.padding(innerPadding)) {
                        items(transacciones.size) { index ->
                            val transaccion = transacciones[index]
                            val colorMonto = if (transaccion.costo > 0) Color.Green else Color.Red

                            Column(
                                modifier = Modifier.fillMaxWidth().padding(vertical = 6.dp)
                                    .background(
                                        color = Color(0xFFE7F2FE),
                                        shape = RoundedCornerShape(12.dp)
                                    )
                                    .clickable {
                                        println("Clicked on: ${transaccion.Descripcion}")
                                    }
                                    .padding(10.dp)
                            ) {
                                Text(
                                    text = transaccion.Descripcion,
                                    style = MaterialTheme.typography.titleMedium.copy(
                                        fontWeight = FontWeight.Bold
                                    )
                                )
                                Spacer(modifier = Modifier.height(4.dp))
                                Text(
                                    text = transaccion.fecha,
                                    style = MaterialTheme.typography.bodySmall.copy(
                                        color = Color.Gray
                                    )
                                )
                                Spacer(modifier = Modifier.height(8.dp))
                                Text(
                                    text = String.format("$%.2f", transaccion.costo),
                                    modifier = Modifier.align(Alignment.End),
                                    style = MaterialTheme.typography.bodyLarge.copy(
                                        color = colorMonto,
                                        fontWeight = FontWeight.SemiBold
                                    )
                                )

                            }
                        }
                    }
                }
            }
        }
    }
}