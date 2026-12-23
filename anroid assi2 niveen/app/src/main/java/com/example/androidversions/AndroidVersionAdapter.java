package com.example.androidversions;

import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.card.MaterialCardView;

import java.util.List;

public class AndroidVersionAdapter extends RecyclerView.Adapter<AndroidVersionAdapter.ViewHolder> {

    public interface OnItemClickListener {
        void onItemClick(AndroidVersion item);
    }

    private final List<AndroidVersion> items;
    private final OnItemClickListener listener;

    public AndroidVersionAdapter(List<AndroidVersion> items, OnItemClickListener listener) {
        this.items = items;
        this.listener = listener;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_android_version, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        AndroidVersion item = items.get(position);
        holder.ivVersion.setImageResource(item.getImageResId());
        holder.tvCodeName.setText(item.getCodeName());
        holder.tvVersion.setText(item.getVersion());

        int cardColor = (position % 2 == 0)
                ? Color.parseColor("#FFFFFF")
                : Color.parseColor("#F3EDF7");
        holder.itemContainer.setCardBackgroundColor(cardColor);

        holder.itemView.setOnClickListener(v -> {
            if (listener != null) {
                listener.onItemClick(item);
            }
        });
    }

    @Override
    public int getItemCount() {
        return items.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        MaterialCardView itemContainer;
        ImageView ivVersion;
        TextView tvCodeName;
        TextView tvVersion;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            itemContainer = itemView.findViewById(R.id.itemContainer);
            ivVersion = itemView.findViewById(R.id.ivVersion);
            tvCodeName = itemView.findViewById(R.id.tvCodeName);
            tvVersion = itemView.findViewById(R.id.tvVersion);
        }
    }
}
