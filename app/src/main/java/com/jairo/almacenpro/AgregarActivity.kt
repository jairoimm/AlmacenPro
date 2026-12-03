package com.jairo.almacenpro

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class AgregarActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_agregar)

        val edtNombreProducto =
            findViewById<EditText>(R.id.edtNombreProducto)

        val edtCategoria =
            findViewById<EditText>(R.id.edtCategoria)

        val edtCantidad =
            findViewById<EditText>(R.id.edtCantidad)

        val edtPrecio =
            findViewById<EditText>(R.id.edtPrecio)

        val btnGuardar =
            findViewById<Button>(R.id.btnGuardar)

        btnGuardar.setOnClickListener {

            val nombre =
                edtNombreProducto.text.toString().trim()

            val categoria =
                edtCategoria.text.toString().trim()

            val cantidad =
                edtCantidad.text.toString().trim()

            val precio =
                edtPrecio.text.toString().trim()

            if (nombre.isEmpty()) {

                edtNombreProducto.error =
                    "Ingrese un nombre"

                edtNombreProducto.requestFocus()
                return@setOnClickListener
            }

            if (categoria.isEmpty()) {

                edtCategoria.error =
                    "Ingrese una categoría"

                edtCategoria.requestFocus()
                return@setOnClickListener
            }

            if (cantidad.isEmpty()) {

                edtCantidad.error =
                    "Ingrese una cantidad"

                edtCantidad.requestFocus()
                return@setOnClickListener
            }

            if (precio.isEmpty()) {

                edtPrecio.error =
                    "Ingrese un precio"

                edtPrecio.requestFocus()
                return@setOnClickListener
            }

            Toast.makeText(
                this,
                "Producto guardado: $nombre",
                Toast.LENGTH_LONG
            ).show()

            val intent =
                Intent(
                    this,
                    DetalleActivity::class.java
                )

            intent.putExtra(
                "nombre_producto",
                nombre
            )

            intent.putExtra(
                "stock_producto",
                cantidad.toInt()
            )

            intent.putExtra(
                "precio_producto",
                precio.toInt()
            )

            startActivity(intent)

        }
    }
}