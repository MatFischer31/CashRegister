package com.example.cashregister;
import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
public class HistoryActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_history);
        RecyclerView recyclerView = findViewById(R.id.recyclerHistory);
        TextView emptyText = findViewById(R.id.txtEmptyHistory);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        HistoryAdapter adapter = new HistoryAdapter(SharedData.history, position -> {
            Intent intent = new Intent(HistoryActivity.this, HistoryDetailsActivity.class);
            intent.putExtra("index", position);
            startActivity(intent);
        });
        recyclerView.setAdapter(adapter);
        if (SharedData.history.isEmpty()) {
            emptyText.setText("No purchases yet.");
        } else {
            emptyText.setText("");
        }
        findViewById(R.id.txtTitle).setOnClickListener(v -> finish());
    }
}
