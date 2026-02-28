package com.example.desafio1

import android.os.Bundle
import android.view.View
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast

class DescuentoRenta : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_descuento_renta)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        val toolbar=findViewById<com.google.android.material.appbar.MaterialToolbar>(R.id.toolbar)
        toolbar.setOnClickListener {
            onBackPressedDispatcher.onBackPressed()
        }
        val inTxtNombre = findViewById<EditText>(R.id.inTxtNombre)
        val inTxtSalario = findViewById<EditText>(R.id.inTxtSalario)
        val btnCalcular = findViewById<com.google.android.material.button.MaterialButton>(R.id.btnCalcular)
        val Rcalculos = findViewById<TextView>(R.id.Rcalculos)
        val RdescAFP = findViewById<TextView>(R.id.RdescAFP)
        val RdescISSS = findViewById<TextView>(R.id.RdescISSS)
        val RdescRenta = findViewById<TextView>(R.id.RdescRenta)
        val RdescTotal = findViewById<TextView>(R.id.RdescTotal)
        val Rtotal = findViewById<TextView>(R.id.Rtotal)
        val cvResultado = findViewById<com.google.android.material.card.MaterialCardView>(R.id.cvResultado)

        fun calcularDescuentos(DesSalario: Double,AFP: Double, ISSS: Double,porRenta: Double,cuotRenta: Double,nombre: String, sobreExcedente: Double){

            val Renta=(DesSalario-sobreExcedente)*porRenta+cuotRenta
            val descTotal=AFP+ISSS+Renta
            val sueldoLiquido=DesSalario-Renta

            val formAFP=String.format("%.2f",AFP)
            val formISSS=String.format("%.2f",ISSS)
            val formRenta=String.format("%.2f",Renta)
            val formDescTotal=String.format("%.2f",descTotal)
            val formSueldoLiquido=String.format("%.2f",sueldoLiquido)

            Rcalculos.text="${nombre.uppercase()}, Tus descuentos son:"
            RdescAFP.text="$formAFP $"
            RdescISSS.text="$formISSS $"
            RdescRenta.text="$formRenta $"
            RdescTotal.text="$formDescTotal $"
            Rtotal.text="$formSueldoLiquido $"

            cvResultado.visibility= View.VISIBLE

        }


        fun ProcesarResultado(){
            val porcAFP=0.0725
            val porcISSS=0.03

            val porcRentaT2=0.10
            val cuotRentaT2=17.67
            val limRentaT2=472.00

            val porcRentaT3=0.20
            val cuotRentaT3=60.00
            val limRentaT3=895.24

            val porcRentaT4=0.30
            val cuotRentaT4=288.57
            val limRentaT4=2038.10

            val nombre=inTxtNombre.text.toString()
            val salario=inTxtSalario.text.toString()

            if(nombre.isNotEmpty() && salario.isNotEmpty()){
                val salario=salario.toDouble()

                if(salario<0){
                    Toast.makeText(this,"El salario no puede ser negativo",Toast.LENGTH_SHORT).show()
                    return
                }

                val AFP=salario*porcAFP
                val ISSS=salario*porcISSS
                val desSalario=salario-AFP-ISSS

                when{
                    desSalario <= limRentaT2 ->calcularDescuentos(desSalario,porcAFP,porcISSS,0.0,0.0,nombre,0.0)
                    desSalario in limRentaT2+0.01..limRentaT3 -> calcularDescuentos(desSalario,AFP,ISSS,porcRentaT2,cuotRentaT2,nombre,limRentaT2)
                    desSalario in limRentaT3+0.01..limRentaT4 -> calcularDescuentos(desSalario,AFP,ISSS,porcRentaT3,cuotRentaT3,nombre,limRentaT3)
                    desSalario > limRentaT4 -> calcularDescuentos(desSalario,AFP,ISSS,porcRentaT4,cuotRentaT4,nombre,limRentaT4)
                }
            }
            else{
                Toast.makeText(this,"Por favor ingrese un nombre y un salario",Toast.LENGTH_SHORT).show()

            }

        }
        btnCalcular.setOnClickListener {
            ProcesarResultado()
        }
    }
}