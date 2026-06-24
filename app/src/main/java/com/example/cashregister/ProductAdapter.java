package com.example.cashregister;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Locale;
public class ProductAdapter extends ArrayAdapter<Product> {
    public ProductAdapter(Context context, ArrayList<Product> products) {
        super(context, 0, products);
    }
    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        if (convertView == null) {
            convertView = LayoutInflater.from(getContext()).inflate(R.layout.row_product, parent, false);
        }
        Product currentProduct = getItem(position);
        TextView nameText = convertView.findViewById(R.id.txtName);
        TextView priceText = convertView.findViewById(R.id.txtPrice);
        TextView quantityText = convertView.findViewById(R.id.txtQty);
        if (currentProduct != null) {
            nameText.setText(currentProduct.getName());
            priceText.setText(String.format(Locale.getDefault(), "$%.2f", currentProduct.getPrice()));
            quantityText.setText(String.valueOf(currentProduct.getQuantity()));
        }
        return convertView;
    }
}
