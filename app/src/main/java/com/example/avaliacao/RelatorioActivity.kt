package com.example.avaliacao

import android.annotation.SuppressLint
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class RelatorioActivity : AppCompatActivity() {

    private lateinit var txtTituloRelatorio: TextView
    private lateinit var txtLinha: TextView
    private lateinit var txtOperador: TextView
    private lateinit var txtResProduzidas: TextView
    private lateinit var txtTempoTotal: TextView
    private lateinit var txtTempoMedio: TextView
    private lateinit var btnNovoRegistro: Button

    @SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_relatorio)

        txtTituloRelatorio = findViewById(R.id.txtTituloRelatorio)
        txtLinha = findViewById(R.id.txtLinha)
        txtOperador = findViewById(R.id.txtOperador)
        txtResProduzidas = findViewById(R.id.txtResProduzidas)
        txtTempoTotal = findViewById(R.id.txtTempoTotal)
        txtTempoMedio = findViewById(R.id.txtTempoMedio)
        btnNovoRegistro = findViewById(R.id.btnNovoRegistro)

        val operador = intent.getStringExtra("operador") ?: "-"
        val linha = intent.getStringExtra("linha") ?: "-"
        val pecas = intent.getIntExtra("pecas", 0)
        val tempoTotal = intent.getLongExtra("tempoTotal", 0)
        val tempoMedio = intent.getDoubleExtra("tempoMedio", 0.0)

        val minutos = tempoTotal / 60
        val segundos = tempoTotal % 60

        txtLinha.text = "Linha de Produção: ${linha.uppercase()}"
        txtOperador.text = "Operador: ${operador.uppercase()}"
        txtResProduzidas.text = "Produzidas: $pecas peças"
        txtTempoTotal.text = "Tempo Total: ${minutos}m ${segundos}s"
        txtTempoMedio.text = "Tempo Médio: ${"%.2f".format(tempoMedio)}s"


        btnNovoRegistro.setOnClickListener {
            finish()
        }
    }
}