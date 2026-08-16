package com.example.intershopping;

import java.text.NumberFormat;
import java.util.Currency;
import java.util.Locale;

public class MoneyUtils {
    public static String formatCOP(double value) {
        NumberFormat formatter = NumberFormat.getCurrencyInstance(new Locale("es", "CO"));
        formatter.setCurrency(Currency.getInstance("COP"));
        formatter.setMaximumFractionDigits(0);
        formatter.setMinimumFractionDigits(0);
        return formatter.format(value);
    }
}
