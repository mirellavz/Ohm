package br.unimes.ohm

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity(R.layout.activity_main) {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        val edt_tensao = findViewById<EditText>(R.id.edt_tensao)
        val edt_resistencia = findViewById<EditText>(R.id.edt_resistencia)
        val edt_corrente = findViewById<EditText>(R.id.edt_corrente)
        val btn_calc = findViewById<Button>(R.id.btn_calc)

        btn_calc.setOnClickListener {
            val tensao = edt_tensao.text.toString()
            val resistencia = edt_resistencia.text.toString()
            val corrente = edt_corrente.text.toString()

            if (tensao.isEmpty()){
                val resultadot = resistencia.toDouble() * corrente.toDouble()

            }



        }


    }
    }


