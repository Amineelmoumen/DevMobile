package com.example.emploipub.activities;

import android.app.Activity;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.android.volley.DefaultRetryPolicy;
import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.JsonArrayRequest;
import com.android.volley.toolbox.Volley;
import com.example.emploipub.R;
import com.example.emploipub.adapters.OffresAdapter;
import com.example.emploipub.models.CvFile;
import com.example.emploipub.models.Offre;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class OffresActivity extends AppCompatActivity implements OffresAdapter.OnCvSelectionNeededListener {

    private RecyclerView recyclerView;
    private OffresAdapter adapter;
    private ArrayList<Offre> offreList;
    private String token;
    private CvFile selectedCvFile;
    private Button btnSelectCv, btnMyApplications, btnRefresh;
    private ProgressBar progressBar;
    private TextView tvEmpty, tvTitle;
    private Offre currentOffreForCvSelection;

    private static final String URL = "http://10.0.2.2:8000/api/offres";
    private static final int REQUEST_SELECT_CV = 1001;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_offres);

        // 🔐 Récupérer le token
        SharedPreferences prefs = getSharedPreferences("auth", MODE_PRIVATE);
        token = prefs.getString("token", null);

        if (token == null) {
            Toast.makeText(this, "Session expirée, reconnectez-vous", Toast.LENGTH_LONG).show();
            startActivity(new Intent(this, LoginActivity.class));
            finish();
            return;
        }

        // Initialiser les vues
        recyclerView = findViewById(R.id.recyclerViewOffres);
        btnSelectCv = findViewById(R.id.btnSelectCv);
        btnMyApplications = findViewById(R.id.btnMyApplications);
        btnRefresh = findViewById(R.id.btnRefresh);
        progressBar = findViewById(R.id.progressBar);
        tvEmpty = findViewById(R.id.tvEmpty);
        tvTitle = findViewById(R.id.tvTitle);

        // Configurer le RecyclerView
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        offreList = new ArrayList<>();
        adapter = new OffresAdapter(this, offreList);
        recyclerView.setAdapter(adapter);

        // Bouton pour sélectionner un CV
        btnSelectCv.setOnClickListener(v -> {
            openCvSelection(null);
        });

        // Bouton pour voir mes candidatures
        btnMyApplications.setOnClickListener(v -> {
            Intent intent = new Intent(this, CandidaturesActivity.class);
            startActivity(intent);
        });

        // Bouton pour rafraîchir
        btnRefresh.setOnClickListener(v -> {
            fetchOffres();
        });

        // Charger les offres
        fetchOffres();
    }

    private void fetchOffres() {
        // Afficher le progress bar et masquer le message vide
        progressBar.setVisibility(View.VISIBLE);
        tvEmpty.setVisibility(View.GONE);

        JsonArrayRequest request = new JsonArrayRequest(
                Request.Method.GET,
                URL,
                null,
                new Response.Listener<JSONArray>() {
                    @Override
                    public void onResponse(JSONArray response) {
                        progressBar.setVisibility(View.GONE);
                        try {
                            offreList.clear();
                            for (int i = 0; i < response.length(); i++) {
                                JSONObject obj = response.getJSONObject(i);
                                Offre offre = new Offre(
                                        obj.getInt("id"),
                                        obj.optString("title", "Titre non disponible"),
                                        obj.optString("description", ""),
                                        obj.optString("company", "Entreprise non spécifiée"),
                                        obj.optString("city", "Ville non spécifiée"),
                                        obj.optString("salary", "Salaire non spécifié"),
                                        obj.optString("deadline", "Date limite non spécifiée")
                                );
                                offreList.add(offre);
                            }
                            adapter.notifyDataSetChanged();

                            // Mettre à jour le CV sélectionné dans l'adaptateur
                            if (selectedCvFile != null) {
                                adapter.setSelectedCvFile(selectedCvFile);
                            }

                            // Afficher message si aucune offre
                            if (offreList.isEmpty()) {
                                tvEmpty.setVisibility(View.VISIBLE);
                                tvEmpty.setText("Aucune offre disponible pour le moment");
                            } else {
                                tvTitle.setText("Offres d'emploi (" + offreList.size() + ")");
                            }

                        } catch (JSONException e) {
                            e.printStackTrace();
                            tvEmpty.setVisibility(View.VISIBLE);
                            tvEmpty.setText("Erreur de format des données");
                            Toast.makeText(OffresActivity.this, "Erreur JSON: " + e.getMessage(), Toast.LENGTH_SHORT).show();
                        }
                    }
                },
                new Response.ErrorListener() {
                    @Override
                    public void onErrorResponse(VolleyError error) {
                        progressBar.setVisibility(View.GONE);
                        tvEmpty.setVisibility(View.VISIBLE);

                        if (error.networkResponse != null) {
                            int statusCode = error.networkResponse.statusCode;
                            if (statusCode == 401) {
                                tvEmpty.setText("Session expirée, veuillez vous reconnecter");
                                Toast.makeText(OffresActivity.this,
                                        "Session expirée, reconnectez-vous",
                                        Toast.LENGTH_LONG).show();
                                startActivity(new Intent(OffresActivity.this, LoginActivity.class));
                                finish();
                            } else if (statusCode == 403) {
                                tvEmpty.setText("Accès non autorisé");
                            } else {
                                tvEmpty.setText("Erreur serveur: " + statusCode);
                            }
                        } else {
                            tvEmpty.setText("Erreur de connexion au serveur");
                            Toast.makeText(OffresActivity.this,
                                    "Vérifiez votre connexion internet",
                                    Toast.LENGTH_LONG).show();
                        }

                        Log.e("OffresActivity", "Erreur Volley: ", error);
                    }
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

        request.setRetryPolicy(new DefaultRetryPolicy(
                15000, // 15 secondes
                DefaultRetryPolicy.DEFAULT_MAX_RETRIES,
                DefaultRetryPolicy.DEFAULT_BACKOFF_MULT
        ));

        RequestQueue queue = Volley.newRequestQueue(this);
        queue.add(request);
    }

    // Implémentation de l'interface OnCvSelectionNeededListener
    @Override
    public void onCvSelectionNeeded(Offre offre) {
        this.currentOffreForCvSelection = offre;
        openCvSelection(offre);
    }

    private void openCvSelection(Offre offre) {
        Intent intent = new Intent(this, CvFilesActivity.class);
        if (offre != null) {
            intent.putExtra("offre", offre);
        }
        startActivityForResult(intent, REQUEST_SELECT_CV);
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        if (resultCode == Activity.RESULT_OK && data != null) {
            if (requestCode == REQUEST_SELECT_CV) {
                // Récupérer le CV sélectionné
                selectedCvFile = (CvFile) data.getSerializableExtra("selected_cv");

                if (selectedCvFile != null) {
                    // Mettre à jour l'adaptateur avec le nouveau CV
                    adapter.setSelectedCvFile(selectedCvFile);
                    Toast.makeText(this, "CV sélectionné: " + selectedCvFile.getFileName(), Toast.LENGTH_SHORT).show();

                    // Si on avait une offre en attente, ouvrir SubmitApplicationActivity
                    if (currentOffreForCvSelection != null) {
                        Intent intent = new Intent(this, SubmitApplicationActivity.class);
                        intent.putExtra("offre", currentOffreForCvSelection);
                        intent.putExtra("selectedCvFile", selectedCvFile);
                        startActivity(intent);
                        currentOffreForCvSelection = null;
                    }
                }
            }
        } else if (resultCode == Activity.RESULT_CANCELED) {
            // L'utilisateur a annulé
            Toast.makeText(this, "Opération annulée", Toast.LENGTH_SHORT).show();
        }
    }

    @Override
    protected void onResume() {
        super.onResume();
        // Rafraîchir les données si nécessaire
        if (adapter != null && selectedCvFile != null) {
            adapter.setSelectedCvFile(selectedCvFile);
        }
    }
}