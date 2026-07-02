package com.example.trabalhomobile

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.content.IntentFilter
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {

    private lateinit var aviaoReceiver: BroadcastReceiver

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val btncCriar = findViewById<Button>(R.id.btnCriar)
        btncCriar.setOnClickListener {
            val intent = Intent(this, CriarPessoa::class.java)
            startActivity(intent)
        }


        aviaoReceiver = object : BroadcastReceiver() {
            override fun onReceive(context: Context?, intent: Intent?) {
                Toast.makeText(context, "Aviso: O status do Modo Avião foi alterado!", Toast.LENGTH_LONG).show()
            }
        }
        val filtro = IntentFilter(Intent.ACTION_AIRPLANE_MODE_CHANGED)
        registerReceiver(aviaoReceiver, filtro)
    }

    override fun onResume() {
        super.onResume()
        val txtStatus = findViewById<TextView>(R.id.txtStatus)
        val prefs = getSharedPreferences("DadosApp", Context.MODE_PRIVATE)
        val listaNomes = prefs.getStringSet("LISTA_PESSOAS", null)

        if (listaNomes != null && listaNomes.isNotEmpty()) {
            txtStatus.text = "Pessoas Cadastradas:\n"  + listaNomes.joinToString(separator = "\n")
        } else {
            txtStatus.text = "Nenhuma Pessoa Cadastrada"
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        unregisterReceiver(aviaoReceiver)
    }
}