package com.jairo.almacenpro

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.firebase.auth.FirebaseAuth
import com.google.android.material.floatingactionbutton.FloatingActionButton

class ListaActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_lista)

        val btnAgregar =
            findViewById<Button>(R.id.btnAgregar)

        val btnCerrarSesion =
            findViewById<Button>(R.id.btnCerrarSesion)

        val fabIA =
            findViewById<FloatingActionButton>(
                R.id.fabIA
            )

        val recyclerProductos =
            findViewById<RecyclerView>(R.id.recyclerProductos)

        val listaProductos = mutableListOf(

            Producto(
                "Arroz Miraflores",
                1500,
                30
            ),

            Producto(
                "Aceite Vegetal",
                4500,
                12
            ),

            Producto(
                "Azúcar Iansa",
                1200,
                20
            ),

            Producto(
                "Leche Colún",
                1300,
                15
            ),

            Producto(
                "Fideos Luchetti",
                900,
                40
            )
        )

        recyclerProductos.layoutManager =
            LinearLayoutManager(this)

        recyclerProductos.adapter =
            ProductoAdapter(listaProductos) { producto ->

                val intent =
                    Intent(
                        this,
                        DetalleActivity::class.java
                    )

                intent.putExtra(
                    "nombre_producto",
                    producto.nombre
                )

                intent.putExtra(
                    "stock_producto",
                    producto.stock
                )

                intent.putExtra(
                    "precio_producto",
                    producto.precio
                )

                startActivity(intent)
            }

        btnAgregar.setOnClickListener {

            startActivity(
                Intent(
                    this,
                    AgregarActivity::class.java
                )
            )
        }

        fabIA.setOnClickListener {

            startActivity(
                Intent(
                    this,
                    IaActivity::class.java
                )
            )
        }

        btnCerrarSesion.setOnClickListener {

            FirebaseAuth.getInstance().signOut()

            startActivity(
                Intent(
                    this,
                    LoginActivity::class.java
                )
            )

            finish()
        }
    }
}