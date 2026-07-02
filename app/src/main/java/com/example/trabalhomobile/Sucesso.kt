package com.example.trabalhomobile

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class Sucesso : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_sucesso)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val txtMensagem = findViewById<TextView>(R.id.txtMensagemSucesso)
        val btnVoltar = findViewById<Button>(R.id.btnVoltarHome)

        val nomeRecebido = intent.getStringExtra("NOME_ENVIADO")
        val dataRecebida = intent.getStringExtra("DATA_ENVIADA")
        txtMensagem.text = "Sucesso! $nomeRecebido foi Cadastrado(a)"
        txtMensagem.text = "suceso! $dataRecebida foi cadastrada"

        btnVoltar.setOnClickListener {
            finish()
        }
    }
}