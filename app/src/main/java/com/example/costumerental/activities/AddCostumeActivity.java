package com.example.costumerental.activities;

import android.os.Bundle;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.android.volley.Request;
import com.android.volley.DefaultRetryPolicy;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.RequestQueue;
import com.android.volley.toolbox.Volley;
import com.example.costumerental.R;
import com.google.android.material.textfield.TextInputEditText;
import com.example.costumerental.api.VolleyApiClient;

import java.util.HashMap;
import java.util.Map;

public class AddCostumeActivity extends AppCompatActivity {

    private TextInputEditText nameEditText;
    private TextInputEditText descriptionEditText;
    private TextInputEditText priceEditText;
    private TextInputEditText sizeEditText;
    private TextInputEditText imageUrlEditText;
    private CheckBox availableCheckBox;
    private Button saveButton;
    private Button cancelButton;

    // ⚠ Remplace l'IP par celle de ton PC
    // Utilise l'URL centralisée
    private final String BASE_URL = VolleyApiClient.BASE_URL + "costumes/add";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_costume);

        // Initialisation des vues
        nameEditText = findViewById(R.id.nameEditText);
        descriptionEditText = findViewById(R.id.descriptionEditText);
        priceEditText = findViewById(R.id.priceEditText);
        sizeEditText = findViewById(R.id.sizeEditText);
        imageUrlEditText = findViewById(R.id.imageUrlEditText);
        availableCheckBox = findViewById(R.id.availableCheckBox);
        saveButton = findViewById(R.id.saveButton);
        cancelButton = findViewById(R.id.cancelButton);

        // Boutons
        saveButton.setOnClickListener(v -> saveCostume());
        cancelButton.setOnClickListener(v -> finish());
    }

    private void saveCostume() {
        String name = nameEditText.getText().toString().trim();
        String description = descriptionEditText.getText().toString().trim();
        String priceStr = priceEditText.getText().toString().trim();
        String size = sizeEditText.getText().toString().trim();
        String imageUrl = imageUrlEditText.getText().toString().trim();
        boolean available = availableCheckBox.isChecked();

        // Validation
        if (name.isEmpty()) {
            nameEditText.setError("Le nom est requis");
            nameEditText.requestFocus();
            return;
        }

        if (priceStr.isEmpty()) {
            priceEditText.setError("Le prix est requis");
            priceEditText.requestFocus();
            return;
        }

        double price;
        try {
            price = Double.parseDouble(priceStr);
        } catch (NumberFormatException e) {
            priceEditText.setError("Prix invalide");
            priceEditText.requestFocus();
            return;
        }

        // Requête POST avec Volley
        StringRequest request = new StringRequest(Request.Method.POST, BASE_URL,
                response -> {
                    Toast.makeText(this, "Costume ajouté avec succès !", Toast.LENGTH_SHORT).show();
                    // Vider formulaire
                    nameEditText.setText("");
                    descriptionEditText.setText("");
                    priceEditText.setText("");
                    sizeEditText.setText("");
                    imageUrlEditText.setText("");
                    availableCheckBox.setChecked(true);
                },
                error -> {
                    if (error.networkResponse != null && error.networkResponse.data != null) {
                        String body = new String(error.networkResponse.data);
                        Toast.makeText(this, "Erreur serveur: " + body, Toast.LENGTH_LONG).show();
                    } else {
                        Toast.makeText(this, "Erreur réseau: " + error.toString(), Toast.LENGTH_LONG).show();
                    }
                }) {
            @Override
            protected Map<String, String> getParams() {
                Map<String, String> params = new HashMap<>();
                params.put("name", name);
                params.put("description", description);
                params.put("price", String.valueOf(price));
                params.put("size", size);
                params.put("image_url", imageUrl.isEmpty() ? "" : imageUrl);
                params.put("available", String.valueOf(available));
                return params;
            }
        };

        // Timeout augmenté pour éviter TimeoutError
        request.setRetryPolicy(new DefaultRetryPolicy(
                15000, // 15 secondes
                DefaultRetryPolicy.DEFAULT_MAX_RETRIES,
                DefaultRetryPolicy.DEFAULT_BACKOFF_MULT));

        RequestQueue queue = Volley.newRequestQueue(this);
        queue.add(request);
    }
}
