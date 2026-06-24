package com.example.cashregister;

import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.Locale;

public class HistoryDetailsActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_history_details);

        TextView detailsText = findViewById(R.id.txtDetails);

        int index = getIntent().getIntExtra("index", -1);

        if (index >= 0 && index < SharedData.history.size()) {
            PurchaseHistory item = SharedData.history.get(index);
            String info = String.format(Locale.getDefault(), 
                "Product: %s\nPrice: %.2f\nPurchase Date: %s", 
                item.getProductName(), 
                item.getTotalPrice(), 
                item.getPurchaseDate());
            detailsText.setText(info);
        } else {
            detailsText.setText("Purchase not found.");
        }

        findViewById(R.id.txtTitle).setOnClickListener(v -> finish());
    }
}
