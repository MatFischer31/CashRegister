package com.example.cashregister;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
public class RestockActivity extends AppCompatActivity {
    private EditText edtQuantity;
    private Product selectedProduct;
    private ProductAdapter adapter;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_restock);
        edtQuantity = findViewById(R.id.edtQuantity);
        ListView list = findViewById(R.id.listProductsRestock);
        adapter = new ProductAdapter(this, SharedData.products);
        list.setAdapter(adapter);
        list.setOnItemClickListener((parent, view, position, id) -> {
            selectedProduct = SharedData.products.get(position);
            Toast.makeText(this, "Selected: " + selectedProduct.getName(), Toast.LENGTH_SHORT).show();
        });
        findViewById(R.id.btnOk).setOnClickListener(v -> restock());
        findViewById(R.id.btnCancel).setOnClickListener(v -> finish());
    }
    private void restock() {
        String qtyStr = edtQuantity.getText().toString().trim();
        if (selectedProduct == null || qtyStr.isEmpty()) {
            Toast.makeText(this, "All fields are REQUIERED", Toast.LENGTH_SHORT).show();
            return;
        }
        try {
            int add = Integer.parseInt(qtyStr);
            if (add <= 0) {
                Toast.makeText(this, "Quantity must be greater than zero.", Toast.LENGTH_SHORT).show();
                return;
            }
            selectedProduct.setQuantity(selectedProduct.getQuantity() + add);
            adapter.notifyDataSetChanged();
            edtQuantity.setText("");
            selectedProduct = null;
            Toast.makeText(this, "Item restocked.", Toast.LENGTH_SHORT).show();
        } catch (NumberFormatException e) {
            Toast.makeText(this, "Invalid quantity!", Toast.LENGTH_SHORT).show();
        }
    }
}
