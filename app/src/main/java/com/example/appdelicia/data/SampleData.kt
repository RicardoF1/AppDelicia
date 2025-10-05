package com.example.appdelicia.data

import com.example.appdelicia.R
import com.example.appdelicia.domain.model.Product

object SampleData {
    val products = listOf(
        Product("p1","Torta de Chocolate",45.5,R.drawable.tarta_chocolate),
        Product("p2","Cheesecake de Fresas",39.9,R.drawable.cheesecake_de_fresas),
        Product("p3","Pie de Manzana",32.0,R.drawable.pie_manzana),
        Product("p4","Créme brulée",23.0,R.drawable.creme_brulee),
        Product("p5","Flan",12.0,R.drawable.flan),
        Product("p6","Tarta de queso",21.0,R.drawable.tarta_de_queso),
        Product("p7","Brownie",15.0,R.drawable.brownie),
        Product("p8","Crêpes",18.0,R.drawable.crepes),
        Product("p9","Queso Helado",20.0,R.drawable.quesohelado)
    )
}
