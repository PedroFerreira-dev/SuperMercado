package com.example.supermercado;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
// Imports que estavam faltando
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private CheckBox chkLeite, chkCarne, chkArroz, chkFeijao, chkRefrigerante;
    private EditText edtResultado;
    private Button btnCalcular;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        btnCalcular = findViewById(R.id.btnCalcular);
        chkArroz = findViewById(R.id.chkArroz);
        chkCarne = findViewById(R.id.chkCarne);
        chkLeite = findViewById(R.id.chkLeite);
        chkFeijao = findViewById(R.id.chkFeijao);
        chkRefrigerante = findViewById(R.id.chkRefrigerante);
        edtResultado = findViewById(R.id.edtResultado);
    } // Fim do onCreate

    public void calcularSoma(View view) {
        // ✅ 1. NOMES DAS VARIÁVEIS DE PREÇO CORRIGIDOS
        double valorArroz = 12.35;
        double valorLeite = 2.48;
        double valorCarne = 23.99;
        double valorFeijao = 4.30;
        double valorRefrigerante = 5.09;

        double soma = 0;

        // Agora o 'if' usa o CheckBox (chkCarne) e a soma usa o preço (valorCarne)
        if (chkCarne.isChecked()) {
            soma = soma + valorCarne;
        }
        if (chkFeijao.isChecked()) {
            soma = soma + valorFeijao;
        }
        if (chkArroz.isChecked()) {
            soma = soma + valorArroz;
        }
        if (chkLeite.isChecked()) {
            soma = soma + valorLeite;
        }
        if (chkRefrigerante.isChecked()) {
            soma = soma + valorRefrigerante;
        }

        // ✅ 2. RESULTADO SENDO MOSTRADO NA TELA
        // O String.format é usado para exibir o valor como moeda (ex: R$ 45.82)
        edtResultado.setText(String.format("R$ %.2f", soma));
    }
}