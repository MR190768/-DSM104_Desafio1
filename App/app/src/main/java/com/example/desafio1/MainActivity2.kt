package com.example.desafio1

import android.os.Bundle
import android.view.View
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.android.material.button.MaterialButton
import com.google.android.material.card.MaterialCardView
import com.google.android.material.textfield.TextInputEditText

class MainActivity2 : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main2)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val toolbar=findViewById<com.google.android.material.appbar.MaterialToolbar>(R.id.toolbar)
        toolbar.setOnClickListener {
            onBackPressedDispatcher.onBackPressed()
        }

        val Notas = arrayOf(
            findViewById<TextInputEditText>(R.id.Nota1),
            findViewById<TextInputEditText>(R.id.Nota2),
            findViewById<TextInputEditText>(R.id.Nota3),
            findViewById<TextInputEditText>(R.id.Nota4),
            findViewById<TextInputEditText>(R.id.Nota5)
        )

        val Porcentajes = arrayOf(
            findViewById<TextInputEditText>(R.id.Porcentaje1),
            findViewById<TextInputEditText>(R.id.Porcentaje2),
            findViewById<TextInputEditText>(R.id.Porcentaje3),
            findViewById<TextInputEditText>(R.id.Porcentaje4),
            findViewById<TextInputEditText>(R.id.Porcentaje5)
        )

        val btnCalcular = findViewById<MaterialButton>(R.id.btnCalcular)
        val cvResultado = findViewById<MaterialCardView>(R.id.cvResultado)
        val tvResultado = findViewById<TextView>(R.id.tvResultado)
        val tvEstado = findViewById<TextView>(R.id.tvEstado)
        val inTxt = findViewById<EditText>(R.id.inTxt)



        fun calcularPromedio(){
            var promedioFinal = 0.0
            var sumaPorcentajes = 0
            val nombre=inTxt.text.toString()
            var camposVacios = false

            for (i in 0..4) {
                val nota = Notas[i].text.toString()
                val porcentaje = Porcentajes[i].text.toString()

                if (nota.isNotEmpty() && porcentaje.isNotEmpty() && nombre.isNotEmpty()) {
                    val nota = nota.toDouble()
                    val porcentaje = porcentaje.toInt()

                    if (nota in 0.0..10.0) {
                        promedioFinal += (nota * (porcentaje / 100.0))
                        sumaPorcentajes += porcentaje
                    } else {
                        Toast.makeText(this, "Las notas deben estar entre 0 y 10", Toast.LENGTH_SHORT).show()
                    }
                } else {
                    camposVacios = true
                }
            }

            if (camposVacios) {
                Toast.makeText(this, "Por favor complete todos los campos", Toast.LENGTH_SHORT).show()
            } else if (sumaPorcentajes != 100) {
                Toast.makeText(this, "La suma de los porcentajes debe ser 100% (Actual: $sumaPorcentajes%)", Toast.LENGTH_LONG).show()
            }
            else {
                cvResultado.visibility = View.VISIBLE
                val formattedPromedio = String.format("%.2f", promedioFinal)
                tvResultado.text = "Promedio: $formattedPromedio"

                if (promedioFinal >= 6.0) {
                    tvEstado.text = "${nombre.uppercase()}, Felicidades has Aprobado"
                    tvEstado.setTextColor(ContextCompat.getColor(this, R.color.Bueno))
                } else {
                    tvEstado.text = "${nombre.uppercase()}, Lastimosamente has Reprobado"
                    tvEstado.setTextColor(ContextCompat.getColor(this, R.color.Malo))
                }
            }
        }

        btnCalcular.setOnClickListener {
            calcularPromedio()
        }
    }
}