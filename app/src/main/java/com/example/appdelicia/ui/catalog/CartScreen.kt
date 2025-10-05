package com.example.appdelicia.ui.cart

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.appdelicia.data.local.CartItem

@Composable
fun CartScreen(
    cartItems: List<CartItem>,
    onUpdate: (CartItem) -> Unit,
    onDelete: (CartItem) -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(12.dp)
    ) {
        // Encabezado
        Text(
            text = "🛒 Carrito de Compras",
            style = MaterialTheme.typography.headlineSmall.copy(
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold
            ),
            modifier = Modifier
                .align(Alignment.CenterHorizontally)
                .padding(vertical = 8.dp)
        )

        Spacer(modifier = Modifier.height(8.dp))

        // Lista de productos
        LazyColumn(
            modifier = Modifier.weight(1f)
        ) {
            items(cartItems) { item ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 6.dp),
                    elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(12.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        // Información del producto
                        Column(
                            modifier = Modifier.weight(1f)
                        ) {
                            Text(item.name, style = MaterialTheme.typography.titleMedium)
                            Text("Precio: S/ ${item.price}")
                            Text("Cantidad: ${item.quantity}")
                        }

                        // Botones
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.End
                        ) {
                            Button(
                                onClick = { onUpdate(item.copy(quantity = item.quantity + 1)) },
                                contentPadding = PaddingValues(horizontal = 8.dp)
                            ) {
                                Text("+")
                            }
                            Spacer(modifier = Modifier.width(6.dp))
                            if (item.quantity > 1) {
                                Button(
                                    onClick = { onUpdate(item.copy(quantity = item.quantity - 1)) },
                                    contentPadding = PaddingValues(horizontal = 8.dp)
                                ) {
                                    Text("-")
                                }
                            } else {
                                Button(
                                    onClick = { onDelete(item) },
                                    contentPadding = PaddingValues(horizontal = 8.dp)
                                ) {
                                    Text("🗑")
                                }
                            }
                        }
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        // Total
        if (cartItems.isNotEmpty()) {
            val total = cartItems.sumOf { it.price * it.quantity }
            Text(
                "Total: S/ $total",
                style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold),
                modifier = Modifier.align(Alignment.End)
            )
        } else {
            Text(
                "Tu carrito está vacío 🛍️",
                modifier = Modifier.align(Alignment.CenterHorizontally),
                style = MaterialTheme.typography.bodyLarge
            )
        }
    }
}

