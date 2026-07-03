package com.example.trabalhomobile

import android.animation.ObjectAnimator
import android.animation.ValueAnimator
import android.os.Bundle
import android.view.View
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

        val bandeiraTopo = findViewById<TextView>(R.id.txtBandeiraTopo)
        val bandeiraBase = findViewById<TextView>(R.id.txtBandeiraBase)

        val nomeRecebido = intent.getStringExtra("NOME_ENVIADO")
        txtMensagem.text = "Sucesso! $nomeRecebido foi Cadastrado(a)"

        fun animarBandeira(view: View) {
            val animator = ObjectAnimator.ofFloat(view, "alpha", 0f, 1f)
            animator.duration = 800
            animator.repeatCount = ValueAnimator.INFINITE
            animator.repeatMode = ValueAnimator.REVERSE
            animator.start()
        }

        animarBandeira(bandeiraTopo)
        animarBandeira(bandeiraBase)

        btnVoltar.setOnClickListener {
            finish()
        }
    }
}