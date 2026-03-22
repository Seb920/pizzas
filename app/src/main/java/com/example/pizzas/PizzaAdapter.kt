package com.example.pizzas

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.BaseAdapter
import android.widget.ImageView
import android.widget.TextView

class PizzaAdapter(
    private val context: Context,
    private val listaPizzas: List<Pizza>
) : BaseAdapter() {

    override fun getCount(): Int = listaPizzas.size

    override fun getItem(position: Int): Any = listaPizzas[position]

    override fun getItemId(position: Int): Long = position.toLong()

    override fun getView(position: Int, convertView: View?, parent: ViewGroup?): View {
        val view = convertView ?: LayoutInflater.from(context)
            .inflate(R.layout.grid_item, parent, false)

        val imgPizza = view.findViewById<ImageView>(R.id.imgPizza)
        val tvNombrePizza = view.findViewById<TextView>(R.id.tvNombrePizza)

        val pizza = listaPizzas[position]
        imgPizza.setImageResource(pizza.imagen)
        tvNombrePizza.text = pizza.nombre

        return view
    }
}