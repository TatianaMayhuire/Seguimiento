package com.ucsm.seguimiento

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class ConversionActividad : AppCompatActivity() {

    private lateinit var etMonto: EditText
    private lateinit var tvResultado: TextView

    private val tasas = mapOf(
        "USD (Dólar)"    to 0.27,
        "EUR (Euro)"     to 0.25,
        "CLP (Peso CL)"  to 245.0,
        "BRL (Real)"     to 1.35
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_conversion)

        etMonto     = findViewById(R.id.etMonto)
        tvResultado = findViewById(R.id.tvResultado)

        findViewById<Button>(R.id.btnConvertir).setOnClickListener {
            convertir()
        }
    }

    private fun convertir() {
        val texto = etMonto.text.toString()
        if (texto.isEmpty()) {
            tvResultado.text = "Por favor ingresa un monto"
            return
        }
        val monto = texto.toDoubleOrNull()
        if (monto == null) {
            tvResultado.text = "Monto inválido"
            return
        }
        val sb = StringBuilder()
        sb.append("S/ %.2f equivale a:\n\n".format(monto))
        for ((moneda, tasa) in tasas) {
            sb.append("  $moneda: %.2f\n".format(monto * tasa))
        }
        tvResultado.text = sb.toString()
    }
}