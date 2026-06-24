package com.example.cashregister;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import java.util.Locale;
public class MainActivity extends AppCompatActivity {
    private TextView txtProduct, txtQuantity, txtTotal;
    private Product selectedProduct;
    private String quantityInput = "";
    private ProductAdapter adapter;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        SharedData.initializeProducts();
        txtProduct = findViewById(R.id.txtProduct);
        txtQuantity = findViewById(R.id.txtQuantity);
        txtTotal = findViewById(R.id.txtTotal);
        ListView list = findViewById(R.id.listProducts);
        adapter = new ProductAdapter(this, SharedData.products);
        list.setAdapter(adapter);
        list.setOnItemClickListener((parent, view, position, id) -> {
            selectedProduct = SharedData.products.get(position);
            txtProduct.setText(selectedProduct.getName());
            updateTotal();
        });
        setupNumberButtons();
        findViewById(R.id.btnBuy).setOnClickListener(v -> buyProduct());
        findViewById(R.id.btnManager).setOnClickListener(v -> {
            startActivity(new Intent(this, ManagerActivity.class));
        });
    }
    @Override
    protected void onResume() {
        super.onResume();
        if (adapter != null) adapter.notifyDataSetChanged();
    }
    private void setupNumberButtons() {
        int[] ids = {R.id.btn0, R.id.btn1, R.id.btn2, R.id.btn3, R.id.btn4, R.id.btn5, R.id.btn6, R.id.btn7, R.id.btn8, R.id.btn9};
        for (int id : ids) {
            Button btn = findViewById(id);
            btn.setOnClickListener(v -> {
                quantityInput += btn.getText().toString();
                txtQuantity.setText(quantityInput);
                updateTotal();
            });
        }
        findViewById(R.id.btnClear).setOnClickListener(v -> {
            quantityInput = "";
            txtQuantity.setText("");
            txtTotal.setText("0.0");
        });
    }
    private void updateTotal() {
        if (selectedProduct == null || quantityInput.isEmpty()) return;
        try {
            int qty = Integer.parseInt(quantityInput);
            txtTotal.setText(String.format(Locale.getDefault(), "%.2f", qty * selectedProduct.getPrice()));
        } catch (NumberFormatException e) {
        }
    }
    private void buyProduct() {
        if (selectedProduct == null || quantityInput.isEmpty()) {
            Toast.makeText(this, "All fields are required!", Toast.LENGTH_SHORT).show();
            return;
        }
        int qty;
        try {
            qty = Integer.parseInt(quantityInput);
        } catch (NumberFormatException e) {
            Toast.makeText(this, "Invalid quantity!", Toast.LENGTH_SHORT).show();
            return;
        }
        if (qty <= 0) {
            Toast.makeText(this, "Quantity must be greater than zero.", Toast.LENGTH_SHORT).show();
            return;
        }
        if (qty > selectedProduct.getQuantity()) {
            Toast.makeText(this, "No enough quantity in the stock!!!", Toast.LENGTH_SHORT).show();
            return;
        }
        double total = qty * selectedProduct.getPrice();
        selectedProduct.setQuantity(selectedProduct.getQuantity() - qty);
        SharedData.history.add(new PurchaseHistory(selectedProduct.getName(), qty, total, new java.util.Date().toString()));
        adapter.notifyDataSetChanged();
        showPurchaseConfirmation(qty, selectedProduct.getName(), total);
        resetUI();
    }
    private void showPurchaseConfirmation(int qty, String name, double total) {
        new AlertDialog.Builder(this)
                .setTitle("Thank You for your purchase")
                .setMessage(String.format(Locale.getDefault(), "Your purchase is %d %s for %.2f", qty, name, total))
                .setPositiveButton("OK", null)
                .show();
    }
    private void resetUI() {
        selectedProduct = null;
        quantityInput = "";
        txtProduct.setText("Product Type");
        txtQuantity.setText("");
        txtTotal.setText("0.0");
    }
}
