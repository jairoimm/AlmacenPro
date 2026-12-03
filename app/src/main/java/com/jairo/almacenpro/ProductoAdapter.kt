package com.jairo.almacenpro

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class ProductoAdapter(
    private val listaProductos: MutableList<Producto>,
    private val onItemClick: (Producto) -> Unit
) : RecyclerView.Adapter<ProductoAdapter.ProductoViewHolder>() {

    class ProductoViewHolder(itemView: View)
        : RecyclerView.ViewHolder(itemView) {

        val txtNombreProducto: TextView =
            itemView.findViewById(R.id.txtNombreProducto)

        val txtPrecioProducto: TextView =
            itemView.findViewById(R.id.txtPrecioProducto)

        val txtStockProducto: TextView =
            itemView.findViewById(R.id.txtStockProducto)

        val btnVender: Button =
            itemView.findViewById(R.id.btnVender)
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): ProductoViewHolder {

        val view = LayoutInflater.from(parent.context)
            .inflate(
                R.layout.item_producto,
                parent,
                false
            )

        return ProductoViewHolder(view)
    }

    override fun onBindViewHolder(
        holder: ProductoViewHolder,
        position: Int
    ) {

        val producto = listaProductos[position]

        holder.itemView.setOnClickListener {
            onItemClick(producto)
        }

        holder.txtNombreProducto.text =
            producto.nombre

        holder.txtPrecioProducto.text =
            "Precio: $${producto.precio}"

        holder.txtStockProducto.text =
            "Stock: ${producto.stock}"

        holder.btnVender.setOnClickListener {

            if (producto.stock > 0) {

                producto.stock--

                holder.txtStockProducto.text =
                    "Stock: ${producto.stock}"
            }
        }
    }

    override fun getItemCount(): Int {
        return listaProductos.size
    }
}