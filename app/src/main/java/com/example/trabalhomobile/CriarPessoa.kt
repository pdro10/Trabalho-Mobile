package com.example.trabalhomobile

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class CriarPessoa : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_criar_pessoa)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val inputNome = findViewById<EditText>(R.id.inputNomePessoa)
        val inputData = findViewById<EditText>(R.id.inputDataPessoa)
        val btnSalvar = findViewById<Button>(R.id.btnSalvar)

        btnSalvar.setOnClickListener {
            val nome = inputNome.text.toString()
            val data = inputData.text.toString()

            if (nome.isNotEmpty() && data.isNotEmpty()) {
                val prefs = getSharedPreferences("DadosApp", Context.MODE_PRIVATE)
                val listaNomes = prefs.getStringSet("LISTA_PESSOAS", mutableSetOf())?.toMutableSet()

                val itemFormatado = "$nome | $data"
                listaNomes?.add(itemFormatado)

                prefs.edit().putStringSet("LISTA_PESSOAS", listaNomes).apply()

                val intent = Intent(this, Sucesso::class.java)
                intent.putExtra("NOME_ENVIADO", nome)
                intent.putExtra("DATA_ENVIADA", data)
                startActivity(intent)
                finish()
            } else {
                if (nome.isEmpty()) inputNome.error = "Digite um nome válido"
                if (data.isEmpty()) inputData.error = "Digite uma data válida"
            }
        }
    }
}