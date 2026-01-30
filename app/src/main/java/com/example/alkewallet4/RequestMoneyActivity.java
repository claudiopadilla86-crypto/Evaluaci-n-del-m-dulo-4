package com.example.alkewallet4;
import android.content.SharedPreferences;
import android.widget.EditText;
import android.widget.Toast;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;

public class RequestMoneyActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_request_money);

        EditText etAmount = findViewById(R.id.etAmount);
        EditText etNote = findViewById(R.id.etNote);

        findViewById(R.id.btnSubmit).setOnClickListener(v -> {

            String texto = etAmount.getText().toString().trim();
            String note = etNote.getText().toString().trim();

            if (texto.isEmpty()) {
                Toast.makeText(this, "Ingresa un monto", Toast.LENGTH_SHORT).show();
                return;
            }

            float monto = Float.parseFloat(texto);

            SharedPreferences prefs = getSharedPreferences("AlkeWalletPrefs", MODE_PRIVATE);

            float saldo = prefs.getFloat("saldo", 0f);

            if (monto > saldo) {
                Toast.makeText(this, "Saldo insuficiente", Toast.LENGTH_SHORT).show();
                return;
            }

            // 1) restar
            saldo -= monto;

            // 2) timestamp (igual que ingreso)
            String timestamp = new java.text.SimpleDateFormat(
                    "dd/MM HH:mm",
                    java.util.Locale.getDefault()
            ).format(new java.util.Date());

            // 3) LOG EN ROJO: OJO el "-" es el PRIMER caracter
            String linea = "- $" + formatMoney(monto)
                    + " | " + timestamp
                    + " | Envío"
                    + (note.isEmpty() ? "" : " | " + note);

            String oldLog = prefs.getString("tx_log", "");
            String newLog = linea + (oldLog.isEmpty() ? "" : "\n" + oldLog);

            prefs.edit()
                    .putFloat("saldo", saldo)
                    .putString("tx_log", newLog)
                    .apply();

            Toast.makeText(this, "Envío realizado", Toast.LENGTH_SHORT).show();
            finish();
        });

    }

    private String formatMoney(float value) {
        java.text.DecimalFormat df = new java.text.DecimalFormat("#,###");
        df.setGroupingUsed(true);
        df.setGroupingSize(3);
        return df.format(Math.round(value));
    }
}
