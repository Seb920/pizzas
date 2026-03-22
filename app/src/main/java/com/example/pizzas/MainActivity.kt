package com.example.pizzas

import android.os.Bundle
import android.widget.GridView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var gridViewPizzas: GridView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        gridViewPizzas = findViewById(R.id.gridViewPizzas)

        val pizzas = listOf(
            Pizza("Hawaiana", R.drawable.pizza_hawaiana),
            Pizza("Pepperoni", R.drawable.pizza_pepperoni),
            Pizza("Americana", R.drawable.pizza_americana),
            Pizza("Vegetariana", R.drawable.pizza_vegetariana),
            Pizza("Suprema", R.drawable.pizza_suprema),
            Pizza("Margarita", R.drawable.pizza_margarita)
        )

        val adapter = PizzaAdapter(this, pizzas)
        gridViewPizzas.adapter = adapter

        gridViewPizzas.setOnItemClickListener { _, _, position, _ ->
            Toast.makeText(
                this,
                "Pizza seleccionada: ${pizzas[position].nombre}",
                Toast.LENGTH_SHORT
            ).show()
        }
    }
}