package com.example.simuladordeinvestimentos

import android.os.Bundle
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import java.text.NumberFormat
import java.util.Locale
import kotlin.math.pow

class Resultado : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_resultado)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val btnVoltar = findViewById<TextView>(R.id.btnVoltar)

        btnVoltar.setOnClickListener {
            finish()
        }

        val formato = NumberFormat.getCurrencyInstance(
            Locale("pt", "BR")
        )


        val inicial = intent.getDoubleExtra("valorInicial", 0.0)
        val aporte = intent.getDoubleExtra("aporteMensal", 0.0)
        val taxaAnual = intent.getDoubleExtra("taxaAnual", 0.0)
        val anos = intent.getIntExtra("tempoAnos", 0)


        val valorFinal = intent.getDoubleExtra("valorFinal", 0.0)
        val totalInvestido = intent.getDoubleExtra("totalInvestido", 0.0)
        val lucro = intent.getDoubleExtra("lucro", 0.0)

                findViewById<TextView>(R.id.txtValorFinal).text =
                    formato.format(valorFinal)

                findViewById<TextView>(R.id.txtTotalInvestido).text =
                    formato.format(totalInvestido)

                findViewById<TextView>(R.id.txtLucro).text =
                    formato.format(lucro)


        val taxaMensal = (1 + taxaAnual / 100)
            .pow(1.0 / 12) - 1

        val ids = listOf(
                    R.id.txtAno1,
                    R.id.txtAno2,
                    R.id.txtAno3,
                    R.id.txtAno4,
                    R.id.txtAno5,
                    R.id.txtAno6,
                    R.id.txtAno7,
                    R.id.txtAno8,
                    R.id.txtAno9,
                    R.id.txtAno10
                )

                for (ano in 1..10) {

                    val campo = findViewById<TextView>(ids[ano - 1])

                    if (ano <= anos) {

                        val meses = ano * 12

                        val montanteInicial =
                            inicial * (1 + taxaMensal).pow(meses)

                        val montanteAportes =
                            if (taxaMensal == 0.0) {
                                aporte * meses
                            } else {
                                aporte *
                                        (((1 + taxaMensal).pow(meses) - 1) /
                                                taxaMensal)
                            }

                        val resultadoAno =
                            montanteInicial + montanteAportes

                        campo.text = formato.format(resultadoAno)

                    } else {
                        campo.text = "—"
                    }
                }
            }
        }
