package com.example.androidversions;

import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class AndroidVersionAdapter extends RecyclerView.Adapter<AndroidVersionAdapter.VersionViewHolder> {

    public interface OnItemClickListener {
        void onItemClick(AndroidVersion item, int position);
    }

    private final List<AndroidVersion> versionList;
    private final OnItemClickListener listener;

    public AndroidVersionAdapter(List<AndroidVersion> versionList, OnItemClickListener listener) {
        this.versionList = versionList;
        this.listener = listener;
    }

    @NonNull
    @Override
    public VersionViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_android_version, parent, false);
        return new VersionViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull VersionViewHolder holder, int position) {
        AndroidVersion item = versionList.get(position);

        holder.tvVersionName.setText(item.getName());
        holder.tvVersionNumber.setText(item.getVersionNumber());
        holder.imgVersion.setImageResource(item.getIconResId());

        // ألوان متناوبة للصفوف
        int bgColor = (position % 2 == 0)
                ? Color.parseColor("#FFFFFF")
                : Color.parseColor("#F1ECF9");
        holder.itemContainer.setBackgroundColor(bgColor);

        holder.cardVersion.setOnClickListener(v -> {
            if (listener != null) {
                listener.onItemClick(item, position);
            }
        });
    }

    @Override
    public int getItemCount() {
        return versionList.size();
    }

    static class VersionViewHolder extends RecyclerView.ViewHolder {
        CardView cardVersion;
        ConstraintLayout itemContainer;
        ImageView imgVersion;
        TextView tvVersionName;
        TextView tvVersionNumber;

        VersionViewHolder(@NonNull View itemView) {
            super(itemView);
            cardVersion = itemView.findViewById(R.id.cardVersion);
            itemContainer = itemView.findViewById(R.id.itemContainer);
            imgVersion = itemView.findViewById(R.id.imgVersion);
            tvVersionName = itemView.findViewById(R.id.tvVersionName);
            tvVersionNumber = itemView.findViewById(R.id.tvVersionNumber);
        }
    }
}