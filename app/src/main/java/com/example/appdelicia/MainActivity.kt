package com.example.appdelicia

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.lifecycle.lifecycleScope
import com.example.appdelicia.data.SampleData
import com.example.appdelicia.data.local.*
import com.example.appdelicia.ui.auth.LoginScreen
import com.example.appdelicia.ui.catalog.CatalogScreen
import com.example.appdelicia.ui.cart.CartScreen
import kotlinx.coroutines.launch
import androidx.compose.ui.text.font.FontWeight

@OptIn(ExperimentalMaterial3Api::class)
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val db = AppDatabase.getDatabase(this)
        val cartDao = db.cartDao()
        val userDao = db.userDao()

        // Registrar usuario por defecto
        lifecycleScope.launch {
            userDao.insert(User("flores@gmail.com", "1234"))
        }

        setContent {
            var loggedIn by remember { mutableStateOf(false) }
            var currentScreen by remember { mutableStateOf("catalog") } // catalog | cart
            val cartItems by cartDao.getAll().collectAsState(initial = emptyList())

            if (!loggedIn) {
                // Login con validación en Room
                LoginScreen(userDao) {
                    loggedIn = true
                }
            } else {
                when (currentScreen) {
                    "catalog" -> {
                        Scaffold(
                            topBar = {
                                TopAppBar(
                                    title = {
                                        Text(
                                            text = "🍰 AppDelicia",
                                            style = MaterialTheme.typography.titleLarge.copy(
                                                fontWeight = FontWeight.Bold
                                            )
                                        )
                                    },
                                    actions = {
                                        Button(
                                            onClick = { currentScreen = "cart" },
                                            colors = ButtonDefaults.buttonColors()
                                        ) {
                                            Text("🛒 ${cartItems.size}")
                                        }
                                    }
                                )
                            }
                        ) { padding ->
                            CatalogScreen(
                                products = SampleData.products,
                                onAdd = { product ->
                                    lifecycleScope.launch {
                                        cartDao.insert(
                                            CartItem(
                                                id = product.id,
                                                name = product.name,
                                                price = product.price
                                            )
                                        )
                                    }
                                }
                            )
                        }
                    }

                    "cart" -> {
                        Scaffold(
                            topBar = {
                                TopAppBar(
                                    title = {
                                        Text(
                                            text = "🛒 Carrito de compras",
                                            style = MaterialTheme.typography.titleLarge.copy(
                                                fontWeight = FontWeight.Bold
                                            )
                                        )
                                    },
                                    navigationIcon = {
                                        Button(onClick = { currentScreen = "catalog" }) {
                                            Text("← Volver")
                                        }
                                    }
                                )
                            }
                        ) { padding ->
                            CartScreen(
                                cartItems = cartItems,
                                onUpdate = { item ->
                                    lifecycleScope.launch { cartDao.insert(item) }
                                },
                                onDelete = { item ->
                                    lifecycleScope.launch { cartDao.delete(item) }
                                }
                            )
                        }
                    }
                }
            }
        }
    }
}




