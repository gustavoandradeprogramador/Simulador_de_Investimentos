package com.example.simuladordeinvestimentos

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.android.material.textfield.TextInputEditText
import kotlin.math.pow




class Configuracao_de_Dados : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_configuracao_de_dados)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val valorInicial = findViewById<TextInputEditText>(R.id.Valor_inicial)
        val aporteMensal = findViewById<TextInputEditText>(R.id.aporteMensal)
        val taxaJuros = findViewById<TextInputEditText>(R.id.taxaJuros)
        val tempoAnos = findViewById<TextInputEditText>(R.id.tempoAnos)
        val btnCalcular = findViewById<Button>(R.id.btn_calcular)

                btnCalcular.setOnClickListener {

                    fun converterValor(texto: String): Double {
                        val valor = texto
                            .replace("R$", "")
                            .replace(" ", "")
                            .replace(".", "")
                            .replace(",", ".")

                        return valor.toDoubleOrNull() ?: 0.0
                    }

                    val inicial = converterValor(valorInicial.text.toString())
                    val aporte = converterValor(aporteMensal.text.toString())
                    val taxaAnual = taxaJuros.text.toString()
                        .replace(",", ".").toDoubleOrNull()
                    val anos = tempoAnos.text.toString().toIntOrNull()

                    if (taxaAnual == null || anos == null ||
                        inicial < 0 || aporte < 0 ||
                        taxaAnual < 0 || anos <= 0
                    ) {
                        Toast.makeText(
                            this,
                            "Confira os valores informados.",
                            Toast.LENGTH_SHORT
                        ).show()
                        return@setOnClickListener
                    }

                    val meses = anos * 12

                    val taxaMensal = (1 + taxaAnual / 100).pow(1.0 / 12) - 1

                    val montanteInicial =
                        inicial * (1 + taxaMensal).pow(meses)

                    val montanteAportes = if (taxaMensal == 0.0) {
                        aporte * meses
                    } else {
                        aporte * (
                                ((1 + taxaMensal).pow(meses) - 1) / taxaMensal
                                )
                    }

                    val valorFinal = montanteInicial + montanteAportes

                    val totalInvestido = inicial + (aporte * meses)

                    val lucro = valorFinal - totalInvestido

                    val intent = Intent(this, Resultado::class.java)

                    intent.putExtra("valorFinal", valorFinal)
                    intent.putExtra("totalInvestido", totalInvestido)
                    intent.putExtra("lucro", lucro)
                    intent.putExtra("tempoAnos", anos)

                    intent.putExtra("valorFinal", valorFinal)
                    intent.putExtra("totalInvestido", totalInvestido)
                    intent.putExtra("lucro", lucro)

                    intent.putExtra("valorInicial", inicial)
                    intent.putExtra("aporteMensal", aporte)
                    intent.putExtra("taxaAnual", taxaAnual)
                    intent.putExtra("tempoAnos", anos)


                    startActivity(intent)
                }
            }
        }
