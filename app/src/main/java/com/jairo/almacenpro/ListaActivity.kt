package com.jairo.almacenpro

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.auth.FirebaseAuth

class ListaActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_lista)

        val btnAgregar = findViewById<Button>(R.id.btnAgregar)

        val btnCerrarSesion =
            findViewById<Button>(R.id.btnCerrarSesion)

        btnAgregar.setOnClickListener {

            startActivity(
                Intent(
                    this,
                    AgregarActivity::class.java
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