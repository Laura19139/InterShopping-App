package com.example.intershopping;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class DashboardActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dashboard);

        UserSession session = SessionManager.getCurrentSession(this);
        if (session == null) {
            startActivity(new Intent(this, LoginActivity.class));
            finish();
            return;
        }

        TextView greetingText = findViewById(R.id.greetingText);
        Button productsButton = findViewById(R.id.productsButton);
        Button logoutButton = findViewById(R.id.logoutButton);

        greetingText.setText("Bienvenido, " + session.getName());

        productsButton.setOnClickListener(v -> startActivity(new Intent(this, ProductsActivity.class)));
        logoutButton.setOnClickListener(v -> {
            SessionManager.clearSession(this);
            startActivity(new Intent(this, LoginActivity.class));
            finish();
        });
    }
}
