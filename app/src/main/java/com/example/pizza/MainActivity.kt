package com.example.pizza

import android.content.Intent
import android.os.Bundle
import android.widget.GridView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.activity.enableEdgeToEdge
class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        val intentBackgroundService = Intent(this, PushNotification::class.java)
        startService(intentBackgroundService)

        val gridView = findViewById<GridView>(R.id.gridViewPizzas)


        val listaPizzas = listOf(
            Pizza("Margherita",    "Clásica con tomate y mozzarella",      R.drawable.pizza_margherita),
            Pizza("Pepperoni",     "Con abundante pepperoni picante",       R.drawable.pizza_pepperoni),
            Pizza("Hawaiana",      "Jamón, piña y queso fundido",           R.drawable.pizza_hawaiana),
            Pizza("Cuatro Quesos", "Mozzarella, gouda, parmesano y azul",   R.drawable.pizza_cuatro_quesos),
            Pizza("Vegetariana",   "Pimientos, champiñones y cebolla",      R.drawable.pizza_vegetariana),
            Pizza("BBQ Pollo",     "Pollo a la BBQ con cebolla morada",     R.drawable.pizza_bbq_pollo),
            Pizza("Prosciutto",    "Jamón serrano y rúcula fresca",         R.drawable.pizza_prosciutto),
            Pizza("Napolitana",    "Anchoas, aceitunas y alcaparras",       R.drawable.pizza_napolitana),
            Pizza("Diavola",       "Salami picante y guindilla",            R.drawable.pizza_diavola),
            Pizza("Funghi",        "Champiñones salteados y trufa",         R.drawable.pizza_funghi),
            Pizza("Capricciosa",   "Jamón, champiñones y alcachofas",       R.drawable.pizza_capricciosa),
            Pizza("Calzone",       "Pizza doblada rellena al horno",        R.drawable.pizza_calzone)
        )

        val adapter = PizzaAdapter(this, listaPizzas)
        gridView.adapter = adapter


        gridView.setOnItemClickListener { _, _, position, _ ->
            val pizza = listaPizzas[position]
            Toast.makeText(
                this,
                "🍕 ${pizza.nombre}\n${pizza.descripcion}",
                Toast.LENGTH_SHORT
            ).show()
        }
    }
}