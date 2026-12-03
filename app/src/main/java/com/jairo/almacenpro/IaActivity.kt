package com.jairo.almacenpro

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class IaActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_ia)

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
                "Se recomienda mantener stock de seguridad y revisar periódicamente los niveles de inventario."
        }
    }
}