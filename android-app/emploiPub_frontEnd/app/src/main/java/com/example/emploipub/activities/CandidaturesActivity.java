package com.example.emploipub.activities;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.JsonArrayRequest;
import com.android.volley.toolbox.Volley;
import com.example.emploipub.R;
import com.example.emploipub.adapters.CandidaturesAdapter;
import com.example.emploipub.models.Candidature;
import com.example.emploipub.models.Offre;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class CandidaturesActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private CandidaturesAdapter adapter;
    private ArrayList<Candidature> list;
    private String token;
    private ProgressBar progressBar;
    private TextView tvEmpty;
    private TextView tvTitle;

    private static final String URL = "http://10.0.2.2:8000/api/my-candidatures";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_candidatures);

        // Initialisation des vues
        recyclerView = findViewById(R.id.recyclerViewCandidatures);
        progressBar = findViewById(R.id.progressBar);
        tvEmpty = findViewById(R.id.tvEmpty);
        tvTitle = findViewById(R.id.tvTitle);

        // Configuration du RecyclerView
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        list = new ArrayList<>();
        adapter = new CandidaturesAdapter(this, list);
        recyclerView.setAdapter(adapter);

        // Récupération du token
        SharedPreferences prefs = getSharedPreferences("auth", MODE_PRIVATE);
        token = prefs.getString("token", null);

        if (token == null) {
            Toast.makeText(this, "Session expirée, veuillez vous reconnecter", Toast.LENGTH_LONG).show();
            finish();
            return;
        }

        // Charger les candidatures
        fetchCandidatures();
    }

    private void fetchCandidatures() {
        // Afficher le progress bar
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
                            list.clear();

                            for (int i = 0; i < response.length(); i++) {
                                JSONObject obj = response.getJSONObject(i);

                                int id = obj.getInt("id");
                                String status = obj.optString("status", "en_attente");
                                String message = obj.optString("message", "");

                                String offreTitle = "Offre inconnue";
                                String company = "Non spécifiée";
                                String city = "Non spécifiée";

                                // Vérifier si l'objet offre existe
                                if (obj.has("offre") && !obj.isNull("offre")) {
                                    JSONObject offreObj = obj.getJSONObject("offre");
                                    offreTitle = offreObj.optString("title", "Offre inconnue");
                                    company = offreObj.optString("company", "Non spécifiée");
                                    city = offreObj.optString("city", "Non spécifiée");
                                }

                                // Créer l'objet Offre
                                Offre offre = new Offre(
                                        0, // id temporaire
                                        offreTitle,
                                        "",
                                        company,
                                        city,
                                        "",
                                        ""
                                );

                                // Créer la candidature
                                Candidature candidature = new Candidature(
                                        id,
                                        0, // offreId
                                        0, // cvFileId
                                        status,
                                        message,
                                        offre,
                                        null // cvFile
                                );

                                list.add(candidature);
                            }

                            adapter.notifyDataSetChanged();

                            // Afficher message si vide
                            if (list.isEmpty()) {
                                tvEmpty.setVisibility(View.VISIBLE);
                                tvEmpty.setText("Vous n'avez pas encore postulé à des offres");
                            } else {
                                tvTitle.setText("Mes candidatures (" + list.size() + ")");
                            }

                        } catch (JSONException e) {
                            e.printStackTrace();
                            tvEmpty.setVisibility(View.VISIBLE);
                            tvEmpty.setText("Erreur de format des données");
                            Toast.makeText(CandidaturesActivity.this,
                                    "Erreur lors du traitement des données",
                                    Toast.LENGTH_SHORT).show();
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
                                Toast.makeText(CandidaturesActivity.this,
                                        "Session expirée",
                                        Toast.LENGTH_LONG).show();
                            } else if (statusCode == 404) {
                                tvEmpty.setText("Aucune candidature trouvée");
                            } else {
                                tvEmpty.setText("Erreur serveur: " + statusCode);
                            }
                        } else {
                            tvEmpty.setText("Erreur de connexion");
                            Toast.makeText(CandidaturesActivity.this,
                                    "Vérifiez votre connexion internet",
                                    Toast.LENGTH_LONG).show();
                        }

                        Log.e("CandidaturesActivity", "Erreur Volley: ", error);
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

        // Configuration des paramètres de requête
        request.setRetryPolicy(new com.android.volley.DefaultRetryPolicy(
                10000, // 10 secondes
                com.android.volley.DefaultRetryPolicy.DEFAULT_MAX_RETRIES,
                com.android.volley.DefaultRetryPolicy.DEFAULT_BACKOFF_MULT
        ));

        RequestQueue queue = Volley.newRequestQueue(this);
        queue.add(request);
    }

    @Override
    protected void onResume() {
        super.onResume();
        // Rafraîchir les données si nécessaire
        if (adapter != null) {
            fetchCandidatures();
        }
    }
}