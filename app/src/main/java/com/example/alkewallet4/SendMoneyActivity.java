package com.example.alkewallet4;
import android.os.Bundle;
import android.content.SharedPreferences;
import android.widget.Toast;
import android.widget.EditText;
import android.view.View;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;

public class SendMoneyActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_send_money);

        EditText etAmount = findViewById(R.id.etAmount);
        findViewById(R.id.btnSubmit).setOnClickListener(v -> {

            String texto = etAmount.getText().toString().trim().replace(",", ".");

            if (texto.isEmpty()) {
                Toast.makeText(this, "Ingresa un monto", Toast.LENGTH_SHORT).show();
                return;
            }

            float monto;
            try {
                monto = Float.parseFloat(texto);
            } catch (Exception e) {
                Toast.makeText(this, "Monto inválido", Toast.LENGTH_SHORT).show();
                return;
            }

            if (monto <= 0) {
                Toast.makeText(this, "El monto debe ser mayor a 0", Toast.LENGTH_SHORT).show();
                return;
            }

            SharedPreferences prefs = getSharedPreferences("AlkeWalletPrefs", MODE_PRIVATE);
            float saldoActual = prefs.getFloat("saldo", 0f);

            if (monto > saldoActual) {
                Toast.makeText(this, "Saldo insuficiente", Toast.LENGTH_SHORT).show();
                return;
            }

            float nuevoSaldo = saldoActual - monto;
            prefs.edit().putFloat("saldo", nuevoSaldo).apply();

            String anterior = prefs.getString("tx_log", "");
            String nueva = "Envío: $" + monto;
            prefs.edit().putString("tx_log", nueva + "\n" + anterior).apply();


            Toast.makeText(this, "Envío realizado ✅", Toast.LENGTH_SHORT).show();
            finish(); // vuelve a Home
        });


        findViewById(R.id.tvBack).setOnClickListener(v -> finish());
    }
}
