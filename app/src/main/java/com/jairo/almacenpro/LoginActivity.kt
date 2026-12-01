package com.jairo.almacenpro

import android.content.Intent
import android.os.Bundle
import android.util.Patterns
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.auth.FirebaseAuth

class LoginActivity : AppCompatActivity() {

    private lateinit var auth: FirebaseAuth

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        auth = FirebaseAuth.getInstance()

        // Si ya existe sesión activa
        if (auth.currentUser != null) {
            startActivity(Intent(this, ListaActivity::class.java))
            finish()
        }

        setContentView(R.layout.activity_login)

        val edtCorreo = findViewById<EditText>(R.id.edtCorreo)
        val edtPassword = findViewById<EditText>(R.id.edtPassword)

        val btnIngresar = findViewById<Button>(R.id.btnIngresar)
        val btnRegistro = findViewById<Button>(R.id.btnRegistro)

        btnIngresar.setOnClickListener {

            val correo = edtCorreo.text.toString().trim()
            val password = edtPassword.text.toString().trim()

            if (correo.isEmpty()) {
                edtCorreo.error = "Ingrese un correo"
                edtCorreo.requestFocus()
                return@setOnClickListener
            }

            if (!Patterns.EMAIL_ADDRESS.matcher(correo).matches()) {
                edtCorreo.error = "Correo inválido"
                edtCorreo.requestFocus()
                return@setOnClickListener
            }

            if (password.length < 6) {
                edtPassword.error = "La contraseña debe tener al menos 6 caracteres"
                edtPassword.requestFocus()
                return@setOnClickListener
            }

            auth.signInWithEmailAndPassword(correo, password)
                .addOnCompleteListener(this) { task ->

                    if (task.isSuccessful) {

                        Toast.makeText(
                            this,
                            "Inicio de sesión exitoso",
                            Toast.LENGTH_SHORT
                        ).show()

                        startActivity(
                            Intent(this, ListaActivity::class.java)
                        )

                        finish()

                    } else {

                        Toast.makeText(
                            this,
                            "Correo o contraseña incorrectos",
                            Toast.LENGTH_LONG
                        ).show()
                    }
                }
        }

        btnRegistro.setOnClickListener {
            startActivity(
                Intent(this, RegistroActivity::class.java)
            )
        }
    }
}