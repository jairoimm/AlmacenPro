package com.jairo.almacenpro

import android.content.Intent
import android.os.Bundle
import android.util.Patterns
import android.widget.Button
import android.widget.CheckBox
import android.widget.EditText
import android.widget.RadioGroup
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.FirebaseAuthUserCollisionException

class RegistroActivity : AppCompatActivity() {

    private lateinit var auth: FirebaseAuth

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_registro)

        auth = FirebaseAuth.getInstance()

        val edtNombre = findViewById<EditText>(R.id.edtNombre)
        val edtCorreo = findViewById<EditText>(R.id.edtCorreoRegistro)
        val edtPassword = findViewById<EditText>(R.id.edtPasswordRegistro)
        val edtConfirmPassword = findViewById<EditText>(R.id.edtConfirmPassword)

        val rgRol = findViewById<RadioGroup>(R.id.rgRol)
        val chkTerminos = findViewById<CheckBox>(R.id.chkTerminos)

        val btnRegistrar = findViewById<Button>(R.id.btnRegistrar)

        btnRegistrar.setOnClickListener {

            val nombre = edtNombre.text.toString().trim()
            val correo = edtCorreo.text.toString().trim()
            val password = edtPassword.text.toString().trim()
            val confirmPassword = edtConfirmPassword.text.toString().trim()

            if (nombre.isEmpty()) {
                edtNombre.error = "Ingrese nombre completo"
                edtNombre.requestFocus()
                return@setOnClickListener
            }

            if (correo.isEmpty()) {
                edtCorreo.error = "Ingrese correo"
                edtCorreo.requestFocus()
                return@setOnClickListener
            }

            if (!Patterns.EMAIL_ADDRESS.matcher(correo).matches()) {
                edtCorreo.error = "Correo inválido"
                edtCorreo.requestFocus()
                return@setOnClickListener
            }

            if (password.length < 6) {
                edtPassword.error =
                    "La contraseña debe tener al menos 6 caracteres"
                edtPassword.requestFocus()
                return@setOnClickListener
            }

            if (password != confirmPassword) {
                edtConfirmPassword.error =
                    "Las contraseñas no coinciden"
                edtConfirmPassword.requestFocus()
                return@setOnClickListener
            }

            if (rgRol.checkedRadioButtonId == -1) {
                Toast.makeText(
                    this,
                    "Seleccione un rol",
                    Toast.LENGTH_SHORT
                ).show()
                return@setOnClickListener
            }

            if (!chkTerminos.isChecked) {
                Toast.makeText(
                    this,
                    "Debe aceptar los términos y condiciones",
                    Toast.LENGTH_SHORT
                ).show()
                return@setOnClickListener
            }

            auth.createUserWithEmailAndPassword(
                correo,
                password
            )
                .addOnCompleteListener(this) { task ->

                    if (task.isSuccessful) {

                        Toast.makeText(
                            this,
                            "Usuario registrado correctamente",
                            Toast.LENGTH_LONG
                        ).show()

                        startActivity(
                            Intent(
                                this,
                                ListaActivity::class.java
                            )
                        )

                        finish()

                    } else {

                        if (task.exception is FirebaseAuthUserCollisionException) {

                            Toast.makeText(
                                this,
                                "Este correo ya está registrado",
                                Toast.LENGTH_LONG
                            ).show()

                        } else {

                            Toast.makeText(
                                this,
                                task.exception?.message
                                    ?: "Error al registrar usuario",
                                Toast.LENGTH_LONG
                            ).show()
                        }
                    }
                }
        }
    }
}