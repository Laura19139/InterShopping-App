package com.example.intershopping;

import android.content.Intent;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.List;

public class ProductsActivity extends AppCompatActivity {
    private TextView navTooltip;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_products);

        LinearLayout productsNavItem = findViewById(R.id.productsNavItem);
        LinearLayout loginNavItem = findViewById(R.id.loginNavItem);
        LinearLayout registerNavItem = findViewById(R.id.registerNavItem);
        LinearLayout dashboardNavItem = findViewById(R.id.dashboardNavItem);
        LinearLayout logoutNavItem = findViewById(R.id.logoutNavItem);
        navTooltip = findViewById(R.id.navTooltip);

        UserSession session = SessionManager.getCurrentSession(this);
        if (session != null) {
            dashboardNavItem.setVisibility(View.VISIBLE);
            logoutNavItem.setVisibility(View.VISIBLE);
            loginNavItem.setVisibility(View.GONE);
            registerNavItem.setVisibility(View.GONE);
        } else {
            dashboardNavItem.setVisibility(View.GONE);
            logoutNavItem.setVisibility(View.GONE);
            loginNavItem.setVisibility(View.VISIBLE);
            registerNavItem.setVisibility(View.VISIBLE);
        }

        bindNavItem(productsNavItem, "Productos", () -> {
            // Mantener la pantalla actual
        });
        bindNavItem(loginNavItem, "Login", () -> startActivity(new Intent(this, LoginActivity.class)));
        bindNavItem(registerNavItem, "Registro", () -> startActivity(new Intent(this, RegisterActivity.class)));
        bindNavItem(dashboardNavItem, "Dashboard", () -> startActivity(new Intent(this, DashboardActivity.class)));
        bindNavItem(logoutNavItem, "Salir", () -> {
            SessionManager.clearSession(this);
            Intent intent = new Intent(this, ProductsActivity.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
            startActivity(intent);
            finish();
        });

        List<Product> products = ProductRepository.getMockProducts();
        ListView listView = findViewById(R.id.productsListView);
        listView.setAdapter(new ProductAdapter(this, products));
    }

    private void bindNavItem(View itemView, String title, Runnable action) {
        if (itemView == null) {
            return;
        }

        itemView.setOnClickListener(v -> {
            hideTooltip();
            action.run();
        });

        itemView.setOnLongClickListener(v -> {
            showTooltip(v, title);
            return true;
        });

        itemView.setOnHoverListener((v, event) -> {
            if (event.getAction() == MotionEvent.ACTION_HOVER_ENTER || event.getAction() == MotionEvent.ACTION_HOVER_MOVE) {
                showTooltip(v, title);
            } else if (event.getAction() == MotionEvent.ACTION_HOVER_EXIT) {
                hideTooltip();
            }
            return false;
        });
    }

    private void showTooltip(View anchor, String title) {
        navTooltip.setText(title);
        navTooltip.setVisibility(View.VISIBLE);
        navTooltip.measure(View.MeasureSpec.UNSPECIFIED, View.MeasureSpec.UNSPECIFIED);

        float anchorCenterX = anchor.getX() + anchor.getWidth() / 2f;
        float tooltipX = anchorCenterX - (navTooltip.getMeasuredWidth() / 2f);
        float maxX = Math.max(0f, anchor.getRootView().getWidth() - navTooltip.getMeasuredWidth() - 16f);
        navTooltip.setX(Math.min(Math.max(tooltipX, 16f), maxX));
        navTooltip.setY(anchor.getY() - navTooltip.getMeasuredHeight() - 12f);
        navTooltip.bringToFront();
    }

    private void hideTooltip() {
        navTooltip.setVisibility(View.GONE);
    }
}
