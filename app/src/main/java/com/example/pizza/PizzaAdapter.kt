package com.example.pizza

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.BaseAdapter
import android.widget.ImageView
import android.widget.TextView

class PizzaAdapter(
    private val context: Context,
    private val pizzas: List<Pizza>
) : BaseAdapter() {

    override fun getCount(): Int = pizzas.size
    override fun getItem(position: Int): Any = pizzas[position]
    override fun getItemId(position: Int): Long = position.toLong()
    override fun getView(position: Int, convertView: View?, parent: ViewGroup?): View {
        val holder: ViewHolder
        val view: View

        if (convertView == null) {
            view = LayoutInflater.from(context)
                .inflate(R.layout.grid_item_pizza, parent, false)
            holder = ViewHolder(
                imgPizza   = view.findViewById(R.id.imgPizza),
                tvNombre   = view.findViewById(R.id.tvNombrePizza)
            )
            view.tag = holder
        } else {
            view   = convertView
            holder = view.tag as ViewHolder
        }

        val pizza = pizzas[position]
        holder.imgPizza.setImageResource(pizza.imagenResId)
        holder.tvNombre.text = pizza.nombre

        return view
    }

    private data class ViewHolder(
        val imgPizza: ImageView,
        val tvNombre: TextView
    )
}