package com.example.cashregister;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Locale;
public class HistoryAdapter extends RecyclerView.Adapter<HistoryAdapter.HistoryViewHolder> {
    public interface OnHistoryClickListener {
        void onHistoryClick(int position);
    }
    private ArrayList<PurchaseHistory> purchaseList;
    private OnHistoryClickListener clickListener;
    public HistoryAdapter(ArrayList<PurchaseHistory> purchaseList, OnHistoryClickListener clickListener) {
        this.purchaseList = purchaseList;
        this.clickListener = clickListener;
    }
    @NonNull
    @Override
    public HistoryViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.row_history, parent, false);
        return new HistoryViewHolder(view);
    }
    @Override
    public void onBindViewHolder(@NonNull HistoryViewHolder holder, int position) {
        PurchaseHistory item = purchaseList.get(position);
        holder.productName.setText(item.getProductName());
        holder.productQty.setText(String.valueOf(item.getQuantity()));
        holder.productTotal.setText(String.format(Locale.getDefault(), "%.2f", item.getTotalPrice()));
        holder.itemView.setOnClickListener(v -> clickListener.onHistoryClick(position));
    }
    @Override
    public int getItemCount() {
        return purchaseList.size();
    }
    static class HistoryViewHolder extends RecyclerView.ViewHolder {
        TextView productName, productQty, productTotal;
        HistoryViewHolder(View view) {
            super(view);
            productName = view.findViewById(R.id.txtHistoryName);
            productQty = view.findViewById(R.id.txtHistoryQty);
            productTotal = view.findViewById(R.id.txtHistoryTotal);
        }
    }
}
