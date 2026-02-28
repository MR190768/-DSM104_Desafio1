package com.example.desafio1

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import kotlin.math.pow
import kotlin.math.sqrt

class Calculadora : AppCompatActivity() {

    private lateinit var tvResultado: TextView
    private var inputActual = ""
    private var primerOperando: Double? = null
    private var operacionPendiente: String? = null
    private var esNuevoNumero = true

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_calculadora)
        
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        tvResultado = findViewById(R.id.tvResultado)
        tvResultado.text = "0"

        setupButtons()
        setupToolbar()
    }

    private fun setupToolbar() {
        val toolbar = findViewById<com.google.android.material.appbar.MaterialToolbar>(R.id.toolbar)
        toolbar.setNavigationOnClickListener {
            onBackPressedDispatcher.onBackPressed()
        }
    }

    private fun setupButtons() {
        val listenerNumeros = { v: android.view.View ->
            val b = v as Button
            if (esNuevoNumero) {
                inputActual = b.text.toString()
                esNuevoNumero = false
            } else {
                if (!(b.text == "." && inputActual.contains("."))) {
                    inputActual += b.text
                }
            }
            actualizarPantalla(inputActual)
        }

        val idsNumeros = arrayOf(
            R.id.btn0, R.id.btn1, R.id.btn2, R.id.btn3, R.id.btn4,
            R.id.btn5, R.id.btn6, R.id.btn7, R.id.btn8, R.id.btn9, R.id.btnPunto
        )
        idsNumeros.forEach { findViewById<Button>(it).setOnClickListener(listenerNumeros) }

        findViewById<Button>(R.id.btnMas).setOnClickListener { prepararOperacion("+") }
        findViewById<Button>(R.id.btnMenos).setOnClickListener { prepararOperacion("-") }
        findViewById<Button>(R.id.btnMulti).setOnClickListener { prepararOperacion("*") }
        findViewById<Button>(R.id.btnDiv).setOnClickListener { prepararOperacion("/") }
        findViewById<Button>(R.id.btnPotnecia).setOnClickListener { prepararOperacion("^") }

        findViewById<Button>(R.id.btnIgual).setOnClickListener { calcularResultado() }

        findViewById<Button>(R.id.btnRaiz).setOnClickListener {
            if (inputActual.isNotEmpty()) {
                val num = inputActual.toDouble()
                if (num >= 0) {
                    inputActual = sqrt(num).toString()
                    actualizarPantalla(inputActual)
                    esNuevoNumero = true
                } else {
                    actualizarPantalla("Error")
                    inputActual = ""
                    esNuevoNumero = true
                }
            }
        }

        findViewById<Button>(R.id.btnLimpiar).setOnClickListener {
            inputActual = ""
            primerOperando = null
            operacionPendiente = null
            esNuevoNumero = true
            actualizarPantalla("0")
        }

        findViewById<Button>(R.id.btnEliminar).setOnClickListener {
            if (inputActual.isNotEmpty() && !esNuevoNumero) {
                inputActual = inputActual.dropLast(1)
                if (inputActual.isEmpty()) {
                    actualizarPantalla("0")
                } else {
                    actualizarPantalla(inputActual)
                }
            }
        }
    }

    private fun prepararOperacion(op: String) {
        if (inputActual.isNotEmpty()) {
            if (primerOperando != null && operacionPendiente != null) {
                calcularResultado()
            }
            primerOperando = inputActual.toDouble()
            operacionPendiente = op
            esNuevoNumero = true
        }
    }

    private fun calcularResultado() {
        if (primerOperando != null && operacionPendiente != null && inputActual.isNotEmpty()) {
            val segundoOperando = inputActual.toDouble()
            var resultado = 0.0

            when (operacionPendiente) {
                "+" -> resultado = primerOperando!! + segundoOperando
                "-" -> resultado = primerOperando!! - segundoOperando
                "*" -> resultado = primerOperando!! * segundoOperando
                "/" -> {
                    if (segundoOperando != 0.0) {
                        resultado = primerOperando!! / segundoOperando
                    } else {
                        actualizarPantalla("Error")
                        primerOperando = null
                        operacionPendiente = null
                        inputActual = ""
                        esNuevoNumero = true
                        return
                    }
                }
                "^" -> resultado = primerOperando!!.pow(segundoOperando)
            }

            inputActual = if (resultado % 1 == 0.0) {
                resultado.toLong().toString()
            } else {
                resultado.toString()
            }
            
            actualizarPantalla(inputActual)
            primerOperando = null
            operacionPendiente = null
            esNuevoNumero = true
        }
    }

    private fun actualizarPantalla(texto: String) {
        tvResultado.text = texto
    }
}