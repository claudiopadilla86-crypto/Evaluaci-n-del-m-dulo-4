package com.example.alkewallet4;

import android.os.Bundle;
import android.content.Intent;
import android.content.SharedPreferences;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        SharedPreferences prefs = getSharedPreferences("AlkeWalletPrefs", MODE_PRIVATE);
        float saldo = prefs.getFloat("saldo", 0f); // si no existe, parte en 0


        TextView tvAmount = findViewById(R.id.tvAmount);
        tvAmount.setText("$" + saldo);

        String log = prefs.getString("tx_log", "");
        TextView tvLast = findViewById(R.id.tvLast);
        tvLast.setText(log);


        findViewById(R.id.btnSendMoney).setOnClickListener(v -> {
            startActivity(new Intent(MainActivity.this, SendMoneyActivity.class));
        });
        findViewById(R.id.btnRequestMoney).setOnClickListener(v -> {
            startActivity(new Intent(MainActivity.this, RequestMoneyActivity.class));
        });

        findViewById(R.id.imgProfile).setOnClickListener(v -> {
            startActivity(new Intent(MainActivity.this, ProfileActivity.class));
        });


        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

    }

    @Override
    protected void onResume() {
        super.onResume();

        SharedPreferences prefs = getSharedPreferences("AlkeWalletPrefs", MODE_PRIVATE);

        // 1) Saldo (solo tvAmount)
        float saldo = prefs.getFloat("saldo", 0f);
        TextView tvAmount = findViewById(R.id.tvAmount);
        tvAmount.setText("$" + formatCLP(saldo));


        String log = prefs.getString("tx_log", "");
        TextView tvLast = findViewById(R.id.tvLast);

        if (log.isEmpty()) {
            tvLast.setText("Sin transacciones aún.");
        } else {
            tvLast.setText(buildColoredLog(log));
        }


    }
    private String formatCLP(float value) {
        java.text.DecimalFormatSymbols symbols = new java.text.DecimalFormatSymbols();
        symbols.setGroupingSeparator('.'); // miles con punto
        symbols.setDecimalSeparator(',');  // decimales con coma (si llegas a usar)

        java.text.DecimalFormat df = new java.text.DecimalFormat("#,###", symbols);
        df.setGroupingUsed(true);
        df.setGroupingSize(3);

        return df.format(Math.round(value));
    }

    private CharSequence buildColoredLog(String log) {
        android.text.SpannableStringBuilder ssb = new android.text.SpannableStringBuilder();
        String[] lines = log.split("\n");

        for (int i = 0; i < lines.length; i++) {
            String line = lines[i];

            int start = ssb.length();
            ssb.append(line);
            int end = ssb.length();

            // Color según signo
            if (line.startsWith("+")) {
                ssb.setSpan(
                        new android.text.style.ForegroundColorSpan(0xFF2E7D32), // verde
                        start, end,
                        android.text.Spanned.SPAN_EXCLUSIVE_EXCLUSIVE
                );
            } else if (line.startsWith("-")) {
                ssb.setSpan(
                        new android.text.style.ForegroundColorSpan(0xFFC62828), // rojo
                        start, end,
                        android.text.Spanned.SPAN_EXCLUSIVE_EXCLUSIVE
                );
            }

            if (i < lines.length - 1) ssb.append("\n");
        }
        return ssb;
    }

}
