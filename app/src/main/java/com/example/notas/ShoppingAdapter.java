package com.example.notas;

import android.content.Context;
import android.graphics.Paint;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.ImageButton;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.notas.db.DatabaseHelper;
import com.example.notas.db.ShoppingItem;

import java.util.List;

public class ShoppingAdapter extends RecyclerView.Adapter<ShoppingAdapter.ViewHolder> {
    private List<ShoppingItem> items;
    private final Context context;
    private final DatabaseHelper dbHelper;

    public ShoppingAdapter(Context context, List<ShoppingItem> items) {
        this.context = context;
        this.items = items;
        this.dbHelper = new DatabaseHelper(context);
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_shopping, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        ShoppingItem item = items.get(position);
        holder.textProductName.setText(item.getProductName());
        holder.textDate.setText(item.getDate());
        holder.checkboxPurchased.setChecked(item.isPurchased());

        // Aplicar tachado al texto si está comprado
        if (item.isPurchased()) {
            holder.textProductName.setPaintFlags(holder.textProductName.getPaintFlags() | Paint.STRIKE_THRU_TEXT_FLAG);
        } else {
            holder.textProductName.setPaintFlags(holder.textProductName.getPaintFlags() & (~Paint.STRIKE_THRU_TEXT_FLAG));
        }

        holder.checkboxPurchased.setOnClickListener(v -> {
            item.setPurchased(holder.checkboxPurchased.isChecked());
            dbHelper.updateItem(item);
            notifyItemChanged(position);
        });

        holder.buttonDelete.setOnClickListener(v -> {
            dbHelper.deleteItem(item.getId());
            items.remove(position);
            notifyItemRemoved(position);
        });
    }

    @Override
    public int getItemCount() {
        return items.size();
    }

    public void updateItems(List<ShoppingItem> newItems) {
        this.items = newItems;
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        CheckBox checkboxPurchased;
        TextView textProductName;
        TextView textDate;
        ImageButton buttonDelete;

        ViewHolder(View itemView) {
            super(itemView);
            checkboxPurchased = itemView.findViewById(R.id.checkboxPurchased);
            textProductName = itemView.findViewById(R.id.textProductName);
            textDate = itemView.findViewById(R.id.textDate);
            buttonDelete = itemView.findViewById(R.id.buttonDelete);
        }
    }
}
