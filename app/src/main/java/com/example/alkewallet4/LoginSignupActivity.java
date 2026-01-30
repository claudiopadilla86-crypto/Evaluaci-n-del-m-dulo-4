package com.example.alkewallet4;
import android.content.Intent;
import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;



public class LoginSignupActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_login_signup);

        // 1) Click: "¿Ya tiene cuenta?" -> Login
        findViewById(R.id.tvHaveAccount).setOnClickListener(v -> {
            startActivity(new Intent(LoginSignupActivity.this, LoginActivity.class));
        });

        // 2) Click: "Crear nueva cuenta" -> Signup
        findViewById(R.id.btnCreateAccount).setOnClickListener(v -> {
            startActivity(new Intent(LoginSignupActivity.this, SignupActivity.class));
        });

        // 3) Insets (esto va al final y SOLITO)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
}