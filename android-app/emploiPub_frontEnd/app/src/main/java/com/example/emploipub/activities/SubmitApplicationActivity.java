package com.example.emploipub.activities;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.JsonObjectRequest;
import com.android.volley.toolbox.Volley;
import com.example.emploipub.R;
import com.example.emploipub.models.CvFile;
import com.example.emploipub.models.Offre;

import org.json.JSONException;
import org.json.JSONObject;

import java.util.HashMap;
import java.util.Map;

public class SubmitApplicationActivity extends AppCompatActivity {

    private Offre offre;
    private CvFile selectedCvFile;
    private TextView tvOffreTitle, tvCompany, tvCvName;
    private EditText etMessage;
    private Button btnSubmit, btnCancel;
    private String token;

    private static final String URL_CANDIDATURES = "http://10.0.2.2:8000/api/candidatures";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_submit_application);

        // Vérifier les données
        if (!getIntent().hasExtra("offre") || !getIntent().hasExtra("selectedCvFile")) {
            Toast.makeText(this, "Données manquantes", Toast.LENGTH_SHORT).show();
            finish();
            return;
        }

        // Récupérer les données
        offre = (Offre) getIntent().getSerializableExtra("offre");
        selectedCvFile = (CvFile) getIntent().getSerializableExtra("selectedCvFile");

        if (offre == null || selectedCvFile == null) {
            Toast.makeText(this, "Données invalides", Toast.LENGTH_SHORT).show();
            finish();
            return;
        }

        // Récupérer le token
        SharedPreferences prefs = getSharedPreferences("auth", MODE_PRIVATE);
        token = prefs.getString("token", null);

        if (token == null) {
            Toast.makeText(this, "Session expirée", Toast.LENGTH_SHORT).show();
            finish();
            return;
        }

        // Initialiser les vues
        initViews();
        displayInfo();
        setupButtons();
    }

    private void initViews() {
        tvOffreTitle = findViewById(R.id.tvOffreTitle);
        tvCompany = findViewById(R.id.tvCompany);
        tvCvName = findViewById(R.id.tvCvName);
        etMessage = findViewById(R.id.etMessage);
        btnSubmit = findViewById(R.id.btnSubmit);
        btnCancel = findViewById(R.id.btnCancel);
    }

    private void displayInfo() {
        tvOffreTitle.setText(offre.getTitle());
        tvCompany.setText("Entreprise: " + offre.getCompany());
        tvCvName.setText("CV utilisé: " + selectedCvFile.getFileName());
    }

    private void setupButtons() {
        btnCancel.setOnClickListener(v -> finish());

        btnSubmit.setOnClickListener(v -> {
            String message = etMessage.getText().toString().trim();
            submitApplication(message);
        });
    }

    private void submitApplication(String message) {
        try {
            JSONObject jsonBody = new JSONObject();
            jsonBody.put("offre_id", offre.getId());
            jsonBody.put("cv_file_id", selectedCvFile.getId());

            if (!message.isEmpty()) {
                jsonBody.put("message", message);
            }

            JsonObjectRequest request = new JsonObjectRequest(
                    Request.Method.POST,
                    URL_CANDIDATURES,
                    jsonBody,
                    response -> {
                        Toast.makeText(this, "Candidature envoyée avec succès!", Toast.LENGTH_LONG).show();
                        setResult(RESULT_OK);
                        finish();
                    },
                    error -> {
                        String errorMsg = "Erreur lors de l'envoi";
                        if (error.networkResponse != null) {
                            if (error.networkResponse.statusCode == 400) {
                                errorMsg = "Vous avez déjà postulé à cette offre";
                            } else if (error.networkResponse.statusCode == 401) {
                                errorMsg = "Session expirée";
                            }
                        }
                        Toast.makeText(this, errorMsg, Toast.LENGTH_LONG).show();
                    }
            ) {
                @Override
                public Map<String, String> getHeaders() {
                    Map<String, String> headers = new HashMap<>();
                    headers.put("Authorization", "Bearer " + token);
                    headers.put("Accept", "application/json");
                    headers.put("Content-Type", "application/json");
                    return headers;
                }
            };

            RequestQueue queue = Volley.newRequestQueue(this);
            queue.add(request);

        } catch (JSONException e) {
            e.printStackTrace();
            Toast.makeText(this, "Erreur de format", Toast.LENGTH_LONG).show();
        }
    }
}