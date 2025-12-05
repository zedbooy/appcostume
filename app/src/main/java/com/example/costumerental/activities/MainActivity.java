package com.example.costumerental.activities;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.android.volley.Request;
import com.android.volley.toolbox.JsonArrayRequest;
import com.example.costumerental.R;
import com.example.costumerental.adapters.CostumeAdapter;
import com.example.costumerental.api.VolleyApiClient;
import com.example.costumerental.model.CostumeModel;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.gson.Gson;

import org.json.JSONArray;
import org.json.JSONException;

import java.util.ArrayList;
import java.util.List;

/**
 * Main Activity - Displays list of costumes using RecyclerView
 * Now using Volley for REST API calls
 */
public class MainActivity extends AppCompatActivity implements CostumeAdapter.OnItemClickListener {

    private RecyclerView recyclerView;
    private CostumeAdapter adapter;
    private ProgressBar progressBar;
    private TextView emptyTextView;
    private FloatingActionButton fabAddCostume;

    private static final int REQUEST_ADD_COSTUME = 1;
    private static final int REQUEST_EDIT_COSTUME = 2;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Initialize views
        initViews();

        // Setup RecyclerView
        setupRecyclerView();

        // Setup FAB click listener
        fabAddCostume.setOnClickListener(v -> {
            // Navigate to AddCostumeActivity using Explicit Intent
            Intent intent = new Intent(MainActivity.this, AddCostumeActivity.class);
            startActivityForResult(intent, REQUEST_ADD_COSTUME);
        });

        // Load costumes from API
        loadCostumes();
    }

    @Override
    public boolean onCreateOptionsMenu(android.view.Menu menu) {
        // Rental menu temporarily disabled
        // menu.add(0, 1, 0, "View Rentals");
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(android.view.MenuItem item) {
        // Rental navigation temporarily disabled
        // if (item.getItemId() == 1) {
        // Intent intent = new Intent(MainActivity.this, RentalActivity.class);
        // startActivity(intent);
        // return true;
        // }
        return super.onOptionsItemSelected(item);
    }

    /**
     * Initialize all views
     */
    private void initViews() {
        recyclerView = findViewById(R.id.costumesRecyclerView);
        progressBar = findViewById(R.id.progressBar);
        emptyTextView = findViewById(R.id.emptyTextView);
        fabAddCostume = findViewById(R.id.fabAddCostume);
    }

    /**
     * Setup RecyclerView with adapter and layout manager
     */
    private void setupRecyclerView() {
        adapter = new CostumeAdapter(this, this);
        recyclerView.setAdapter(adapter);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
    }

    /**
     * Load costumes from API using Volley
     */
    private void loadCostumes() {
        showLoading(true);

        String url = VolleyApiClient.BASE_URL + "costumes";

        JsonArrayRequest request = new JsonArrayRequest(
                Request.Method.GET,
                url,
                null,
                response -> {
                    showLoading(false);
                    List<CostumeModel> costumes = parseCostumes(response);

                    if (costumes.isEmpty()) {
                        showEmptyState(true);
                    } else {
                        showEmptyState(false);
                        adapter.setCostumes(costumes);
                    }
                },
                error -> {
                    showLoading(false);
                    String errorMsg = "Network error: " + error.getMessage();
                    if (error.networkResponse != null) {
                        errorMsg += "\nStatus Code: " + error.networkResponse.statusCode;
                        try {
                            String responseBody = new String(error.networkResponse.data, "UTF-8");
                            errorMsg += "\nData: " + responseBody;
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                    }
                    Toast.makeText(MainActivity.this, errorMsg, Toast.LENGTH_LONG).show();
                    android.util.Log.e("VolleyError", errorMsg);
                    error.printStackTrace();
                    android.util.Log.e("VolleyError", errorMsg);
                    error.printStackTrace();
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
     * Parse JSON array to list of CostumeModel objects
     */
    private List<CostumeModel> parseCostumes(JSONArray jsonArray) {
        List<CostumeModel> costumes = new ArrayList<>();
        Gson gson = new Gson();

        try {
            for (int i = 0; i < jsonArray.length(); i++) {
                CostumeModel costume = gson.fromJson(jsonArray.getJSONObject(i).toString(), CostumeModel.class);
                costumes.add(costume);
            }
        } catch (JSONException e) {
            e.printStackTrace();
        }

        return costumes;
    }

    /**
     * Handle costume item click - Navigate to detail activity
     * Demonstrates: Passing data with Intent using putExtra
     */
    @Override
    public void onItemClick(CostumeModel costume) {
        Intent intent = new Intent(MainActivity.this, com.example.costumerental.CostumeDetailActivity.class);

        // Pass costume data using putExtra
        intent.putExtra("costume_id", costume.getId());
        intent.putExtra("costume_name", costume.getName());
        intent.putExtra("costume_description", costume.getDescription());
        intent.putExtra("costume_price", costume.getPrice());
        intent.putExtra("costume_size", costume.getSize());
        intent.putExtra("costume_image_url", costume.getImageUrl());
        intent.putExtra("costume_available", costume.isAvailable());

        startActivityForResult(intent, REQUEST_EDIT_COSTUME);
    }

    /**
     * Handle result from AddCostumeActivity or CostumeDetailActivity
     */
    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        if (resultCode == RESULT_OK) {
            // Reload costumes when returning from add/edit/delete
            loadCostumes();
        }
    }

    /**
     * Show/hide loading indicator
     */
    private void showLoading(boolean show) {
        progressBar.setVisibility(show ? View.VISIBLE : View.GONE);
        recyclerView.setVisibility(show ? View.GONE : View.VISIBLE);
    }

    /**
     * Show/hide empty state
     */
    private void showEmptyState(boolean show) {
        emptyTextView.setVisibility(show ? View.VISIBLE : View.GONE);
        recyclerView.setVisibility(show ? View.GONE : View.VISIBLE);
    }
}
