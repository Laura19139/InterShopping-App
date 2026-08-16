package com.example.intershopping;

import android.content.Intent;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        UserSession session = SessionManager.getCurrentSession(this);
        Class<?> target = session != null ? DashboardActivity.class : ProductsActivity.class;
        startActivity(new Intent(this, target));
        finish();
    }
}
