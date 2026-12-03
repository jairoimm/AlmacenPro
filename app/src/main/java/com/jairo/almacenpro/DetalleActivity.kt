package com.jairo.almacenpro

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class DetalleActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_detalle)

        val txtNombreProducto =
            findViewById<TextView>(
                R.id.txtNombreProducto
            )

        val txtCantidad =
            findViewById<TextView>(
                R.id.txtCantidad
            )

        val txtPrecio =
            findViewById<TextView>(
                R.id.txtPrecio
            )

        val nombreProducto =
            intent.getStringExtra(
                "nombre_producto"
            )

        val stockProducto =
            intent.getIntExtra(
                "stock_producto",
                0
            )

        val precioProducto =
            intent.getIntExtra(
                "precio_producto",
                0
            )


        txtNombreProducto.text =
            "Producto: $nombreProducto"

        txtCantidad.text =
            "Stock: $stockProducto"

        txtPrecio.text =
            "Precio: $$precioProducto"

        val btnEditar =
            findViewById<Button>(
                R.id.btnEditar
            )

        val btnEliminar =
            findViewById<Button>(
                R.id.btnEliminar
            )

        btnEditar.setOnClickListener {

            val intent =
                Intent(
                    this,
                    IaActivity::class.java
                )

            intent.putExtra(
                "nombre_producto",
                nombreProducto
            )

            startActivity(intent)
        }

        btnEliminar.setOnClickListener {
            finish()
        }
    }
}