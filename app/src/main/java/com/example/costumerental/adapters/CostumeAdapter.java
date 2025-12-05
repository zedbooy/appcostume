package com.example.costumerental.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.example.costumerental.R;
import com.example.costumerental.model.CostumeModel;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/**
 * RecyclerView Adapter for displaying costume list
 * Uses ViewHolder pattern for efficient scrolling
 */
public class CostumeAdapter extends RecyclerView.Adapter<CostumeAdapter.CostumeViewHolder> {

    private Context context;
    private List<CostumeModel> costumeList;
    private OnItemClickListener listener;

    // Interface for handling item clicks
    public interface OnItemClickListener {
        void onItemClick(CostumeModel costume);
    }

    // Constructor
    public CostumeAdapter(Context context, OnItemClickListener listener) {
        this.context = context;
        this.costumeList = new ArrayList<>();
        this.listener = listener;
    }

    @NonNull
    @Override
    public CostumeViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_costume, parent, false);
        return new CostumeViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull CostumeViewHolder holder, int position) {
        CostumeModel costume = costumeList.get(position);
        
        // Set costume data
        holder.nameTextView.setText(costume.getName());
        holder.descriptionTextView.setText(costume.getDescription());
        holder.priceTextView.setText(String.format(Locale.getDefault(), "$%.2f", costume.getPrice()));
        holder.sizeTextView.setText(costume.getSize());
        
        // Set availability status
        if (costume.isAvailable()) {
            holder.availabilityTextView.setText(R.string.costume_available);
            holder.availabilityTextView.setTextColor(context.getResources().getColor(R.color.available_green));
        } else {
            holder.availabilityTextView.setText(R.string.costume_not_available);
            holder.availabilityTextView.setTextColor(context.getResources().getColor(R.color.unavailable_red));
        }
        
        // Load image using Glide
        if (costume.getImageUrl() != null && !costume.getImageUrl().isEmpty()) {
            Glide.with(context)
                    .load(costume.getImageUrl())
                    .placeholder(R.drawable.ic_costume_placeholder)
                    .error(R.drawable.ic_costume_placeholder)
                    .into(holder.imageView);
        } else {
            holder.imageView.setImageResource(R.drawable.ic_costume_placeholder);
        }
        
        // Handle item click
        holder.cardView.setOnClickListener(v -> {
            if (listener != null) {
                listener.onItemClick(costume);
            }
        });
    }

    @Override
    public int getItemCount() {
        return costumeList.size();
    }

    // Update the list with new data
    public void setCostumes(List<CostumeModel> costumes) {
        this.costumeList = costumes;
        notifyDataSetChanged();
    }

    // ViewHolder class
    static class CostumeViewHolder extends RecyclerView.ViewHolder {
        CardView cardView;
        ImageView imageView;
        TextView nameTextView;
        TextView descriptionTextView;
        TextView priceTextView;
        TextView sizeTextView;
        TextView availabilityTextView;

        public CostumeViewHolder(@NonNull View itemView) {
            super(itemView);
            cardView = itemView.findViewById(R.id.cardView);
            imageView = itemView.findViewById(R.id.costumeImageView);
            nameTextView = itemView.findViewById(R.id.costumeNameTextView);
            descriptionTextView = itemView.findViewById(R.id.costumeDescriptionTextView);
            priceTextView = itemView.findViewById(R.id.costumePriceTextView);
            sizeTextView = itemView.findViewById(R.id.costumeSizeTextView);
            availabilityTextView = itemView.findViewById(R.id.availabilityTextView);
        }
    }
}
