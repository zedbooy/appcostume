package com.example.costumerental.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.costumerental.R;
import com.example.costumerental.model.Rental;

import java.util.ArrayList;
import java.util.List;

/**
 * Adapter for displaying rental list in RecyclerView
 * Demonstrates: ViewHolder pattern, data binding, click listeners
 */
public class RentalAdapter extends RecyclerView.Adapter<RentalAdapter.RentalViewHolder> {

    private Context context;
    private List<Rental> rentals;
    private OnItemClickListener listener;

    /**
     * Interface for handling item clicks
     */
    public interface OnItemClickListener {
        void onItemClick(Rental rental);
    }

    /**
     * Constructor
     */
    public RentalAdapter(Context context, OnItemClickListener listener) {
        this.context = context;
        this.rentals = new ArrayList<>();
        this.listener = listener;
    }

    @NonNull
    @Override
    public RentalViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_rental, parent, false);
        return new RentalViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull RentalViewHolder holder, int position) {
        Rental rental = rentals.get(position);
        holder.bind(rental, listener);
    }

    @Override
    public int getItemCount() {
        return rentals.size();
    }

    /**
     * Update the rental list
     */
    public void setRentals(List<Rental> rentals) {
        this.rentals = rentals;
        notifyDataSetChanged();
    }

    /**
     * ViewHolder class for rental items
     */
    static class RentalViewHolder extends RecyclerView.ViewHolder {
        TextView costumeName;
        TextView renterName;
        TextView rentalDates;
        TextView duration;
        TextView status;
        TextView totalPrice;
        Context context;

        public RentalViewHolder(@NonNull View itemView) {
            super(itemView);
            context = itemView.getContext();
            costumeName = itemView.findViewById(R.id.costumeName);
            renterName = itemView.findViewById(R.id.renterName);
            rentalDates = itemView.findViewById(R.id.rentalDates);
            duration = itemView.findViewById(R.id.duration);
            status = itemView.findViewById(R.id.status);
            totalPrice = itemView.findViewById(R.id.totalPrice);
        }

        public void bind(final Rental rental, final OnItemClickListener listener) {
            // Set costume name
            if (rental.getCostume() != null) {
                costumeName.setText(rental.getCostume().getName());
            } else {
                costumeName.setText("Costume ID: " + rental.getCostumeId());
            }

            // Set renter name
            renterName.setText(rental.getRenterName());

            // Set rental dates
            String dates = rental.getRentalStartDate() + " to " + rental.getRentalEndDate();
            rentalDates.setText(dates);

            // Set duration
            duration.setText(rental.getRentalDurationDays() + " days");

            // Set status with color
            status.setText(rental.getStatus().toUpperCase());
            switch (rental.getStatus().toLowerCase()) {
                case "active":
                    status.setTextColor(context.getResources().getColor(android.R.color.holo_green_dark));
                    break;
                case "completed":
                    status.setTextColor(context.getResources().getColor(android.R.color.holo_blue_dark));
                    break;
                case "cancelled":
                    status.setTextColor(context.getResources().getColor(android.R.color.holo_red_dark));
                    break;
            }

            // Set total price
            totalPrice.setText(String.format("$%.2f", rental.getTotalPrice()));

            // Set click listener
            itemView.setOnClickListener(v -> {
                if (listener != null) {
                    listener.onItemClick(rental);
                }
            });
        }
    }
}
