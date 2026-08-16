package com.example.intershopping;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import java.util.List;

public class ProductAdapter extends ArrayAdapter<Product> {
    public ProductAdapter(@NonNull Context context, @NonNull List<Product> products) {
        super(context, R.layout.item_product, products);
    }

    @NonNull
    @Override
    public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
        View view = convertView;
        if (view == null) {
            view = LayoutInflater.from(getContext()).inflate(R.layout.item_product, parent, false);
        }

        Product product = getItem(position);
        if (product == null) {
            return view;
        }

        TextView nameText = view.findViewById(R.id.productName);
        TextView categoryText = view.findViewById(R.id.productCategory);
        TextView priceText = view.findViewById(R.id.productPrice);
        TextView stockText = view.findViewById(R.id.productStock);

        nameText.setText(product.getName());
        categoryText.setText(product.getCategory());
        priceText.setText(MoneyUtils.formatCOP(product.getPrice()));
        stockText.setText("Stock: " + product.getStock());

        return view;
    }
}
