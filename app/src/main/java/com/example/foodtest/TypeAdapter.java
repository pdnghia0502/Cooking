package com.example.foodtest;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class TypeAdapter extends RecyclerView.Adapter<TypeAdapter.ViewHolder> {

    private List<String> types;
    private OnTypeClickListener onTypeClickListener;

    public TypeAdapter(List<String> types, OnTypeClickListener onTypeClickListener) {
        this.types = types;
        this.onTypeClickListener = onTypeClickListener;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_type, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        String type = types.get(position);
        holder.tvType.setText(type);

        holder.itemView.setOnClickListener(view -> {
            if (onTypeClickListener != null) {
                onTypeClickListener.onTypeClick(type);
            }
        });
    }

    @Override
    public int getItemCount() {
        return types.size();
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvType;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvType = itemView.findViewById(R.id.tvType);
        }
    }

    public interface OnTypeClickListener {
        void onTypeClick(String type);
    }
}
