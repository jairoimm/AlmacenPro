package com.jairo.almacenpro

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import android.widget.ArrayAdapter
import android.widget.Spinner

class IaActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_ia)

        val txtProductoSeleccionado =
            findViewById<TextView>(
                R.id.txtProductoSeleccionado
            )
        val nombreProducto =
            intent.getStringExtra(
                "nombre_producto"
            )
        if (!nombreProducto.isNullOrEmpty()) {

            txtProductoSeleccionado.text =
                "Producto seleccionado: $nombreProducto"

        }
        val productos = mutableListOf(
            "Arroz Miraflores",
            "Aceite Vegetal",
            "Azúcar Iansa",
            "Leche Colún",
            "Fideos Luchetti"
        )

        // Si llega un producto por Intent y no está en la lista, lo agregamos al inicio
        if (!nombreProducto.isNullOrEmpty()) {
            txtProductoSeleccionado.text = "Producto seleccionado: $nombreProducto"
            if (!productos.contains(nombreProducto)) {
                productos.add(0, nombreProducto)
            }
        }

        val adapter = ArrayAdapter(
            this,
            android.R.layout.simple_spinner_item,
            productos
        )
        val spinnerProductos = findViewById<Spinner>(R.id.spinnerProductos)
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spinnerProductos.adapter = adapter



        val edtPreguntaIA =
            findViewById<EditText>(
                R.id.edtPreguntaIA
            )

        val txtRespuestaIA =
            findViewById<TextView>(
                R.id.txtRespuestaIA
            )

        val btnConsultarIA =
            findViewById<Button>(
                R.id.btnConsultarIA
            )

        btnConsultarIA.setOnClickListener {

            val pregunta =
                edtPreguntaIA.text.toString().trim()

            if (pregunta.isEmpty()) {

                edtPreguntaIA.error =
                    "Ingrese una consulta"

                edtPreguntaIA.requestFocus()

                return@setOnClickListener
            }

            txtRespuestaIA.text =
                if (!nombreProducto.isNullOrEmpty()) {

                    "Consulta recibida sobre $nombreProducto.\n\nSe recomienda mantener stock de seguridad y revisar periódicamente los niveles de inventario."

                } else {

                    "Se recomienda mantener stock de seguridad y revisar periódicamente los niveles de inventario."

                }

        }
    }
}