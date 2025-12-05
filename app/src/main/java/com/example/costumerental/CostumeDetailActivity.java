package com.example.costumerental;

import android.app.AlertDialog;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.android.volley.Request;
import com.android.volley.toolbox.JsonObjectRequest;
import com.bumptech.glide.Glide;
import com.example.costumerental.activities.AddCostumeActivity;
import com.example.costumerental.api.VolleyApiClient;

import java.util.Locale;

/**
 * Costume Detail Activity
 * Demonstrates: Displaying detailed data, Edit/Delete operations, AlertDialog
 */
public class CostumeDetailActivity extends AppCompatActivity {

    private ImageView costumeImageView;
    private TextView nameTextView;
    private TextView descriptionTextView;
    private TextView priceTextView;
    private TextView sizeTextView;
    private TextView availabilityTextView;
    private Button editButton;
    private Button deleteButton;
    private Button rentButton;

    private Long costumeId;
    private String costumeName;
    private String costumeDescription;
    private double costumePrice;
    private String costumeSize;
    private String costumeImageUrl;
    private boolean costumeAvailable;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_costume_detail);

        // Initialize views
        initViews();

        // Get data from Intent
        getCostumeDataFromIntent();

        // Display costume details
        displayCostumeDetails();

        // Setup button listeners
        setupListeners();
    }

    /**
     * Initialize all views
     */
    private void initViews() {
        costumeImageView = findViewById(R.id.costumeImageView);
        nameTextView = findViewById(R.id.costumeNameTextView);
        descriptionTextView = findViewById(R.id.costumeDescriptionTextView);
        priceTextView = findViewById(R.id.costumePriceTextView);
        sizeTextView = findViewById(R.id.costumeSizeTextView);
        availabilityTextView = findViewById(R.id.availabilityTextView);
        editButton = findViewById(R.id.editButton);
        deleteButton = findViewById(R.id.deleteButton);
        rentButton = findViewById(R.id.rentButton);
    }

    /**
     * Get costume data from Intent extras
     * Demonstrates: Receiving data passed via Intent
     */
    private void getCostumeDataFromIntent() {
        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            costumeId = extras.getLong("costume_id");
            costumeName = extras.getString("costume_name");
            costumeDescription = extras.getString("costume_description");
            costumePrice = extras.getDouble("costume_price");
            costumeSize = extras.getString("costume_size");
            costumeImageUrl = extras.getString("costume_image_url");
            costumeAvailable = extras.getBoolean("costume_available");
        }
    }

    /**
     * Display costume details in UI
     */
    private void displayCostumeDetails() {
        nameTextView.setText(costumeName);
        descriptionTextView.setText(costumeDescription);
        priceTextView.setText(String.format(Locale.getDefault(), "$%.2f", costumePrice));
        sizeTextView.setText(getString(R.string.costume_size) + ": " + costumeSize);

        // Set availability
        if (costumeAvailable) {
            availabilityTextView.setText(R.string.costume_available);
            availabilityTextView.setTextColor(getResources().getColor(R.color.available_green));
        } else {
            availabilityTextView.setText(R.string.costume_not_available);
            availabilityTextView.setTextColor(getResources().getColor(R.color.unavailable_red));
        }

        // Load image
        if (costumeImageUrl != null && !costumeImageUrl.isEmpty()) {
            Glide.with(this)
                    .load(costumeImageUrl)
                    .placeholder(R.drawable.ic_costume_placeholder)
                    .error(R.drawable.ic_costume_placeholder)
                    .into(costumeImageView);
        }

        // Hide rent button (rental functionality temporarily disabled)
        rentButton.setVisibility(android.view.View.GONE);
    }

    /**
     * Setup button click listeners
     */
    private void setupListeners() {
        editButton.setOnClickListener(v -> editCostume());
        deleteButton.setOnClickListener(v -> confirmDelete());
        rentButton.setOnClickListener(v -> rentCostume());
    }

    /**
     * Rent costume - temporarily disabled
     */
    private void rentCostume() {
        Toast.makeText(this, "Rental functionality temporarily disabled", Toast.LENGTH_SHORT).show();
    }

    /**
     * Navigate to edit costume
     * Demonstrates: Passing data to another activity for editing
     */
    private void editCostume() {
        Intent intent = new Intent(CostumeDetailActivity.this, AddCostumeActivity.class);

        // Pass all costume data
        intent.putExtra("costume_id", costumeId);
        intent.putExtra("costume_name", costumeName);
        intent.putExtra("costume_description", costumeDescription);
        intent.putExtra("costume_price", costumePrice);
        intent.putExtra("costume_size", costumeSize);
        intent.putExtra("costume_image_url", costumeImageUrl);
        intent.putExtra("costume_available", costumeAvailable);

        startActivityForResult(intent, 1);
    }

    /**
     * Show confirmation dialog before deleting
     * Demonstrates: AlertDialog usage
     */
    private void confirmDelete() {
        new AlertDialog.Builder(this)
                .setTitle(R.string.delete)
                .setMessage(R.string.confirm_delete)
                .setPositiveButton(R.string.yes, (dialog, which) -> deleteCostume())
                .setNegativeButton(R.string.no, null)
                .show();
    }

    /**
     * Delete costume via API using Volley
     */
    private void deleteCostume() {
        String url = VolleyApiClient.BASE_URL + "costumes/" + costumeId;

        JsonObjectRequest request = new JsonObjectRequest(
                Request.Method.DELETE,
                url,
                null,
                response -> {
                    Toast.makeText(CostumeDetailActivity.this, R.string.success_deleted, Toast.LENGTH_SHORT).show();
                    setResult(RESULT_OK);
                    finish();
                },
                error -> {
                    String errorMsg = "Error: " + (error.getMessage() != null ? error.getMessage() : "Network error");
                    Toast.makeText(CostumeDetailActivity.this, errorMsg, Toast.LENGTH_LONG).show();
                }) {
            @Override
            public java.util.Map<String, String> getHeaders() {
                java.util.Map<String, String> params = new java.util.HashMap<>();
                params.put("Bypass-Tunnel-Reminder", "true");
                return params;
            }
        };

        VolleyApiClient.getInstance(this).addToRequestQueue(request);
    }

    /**
     * Handle result from edit activity
     */
    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        if (resultCode == RESULT_OK) {
            // Return to MainActivity to refresh list
            setResult(RESULT_OK);
            finish();
        }
    }
}
