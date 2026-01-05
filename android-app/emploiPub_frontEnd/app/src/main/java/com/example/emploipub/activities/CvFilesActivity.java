package com.example.emploipub.activities;

import android.app.Activity;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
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
import com.example.emploipub.adapters.CvFilesAdapter;
import com.example.emploipub.models.CvFile;
import com.example.emploipub.models.Offre;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class CvFilesActivity extends AppCompatActivity implements CvFilesAdapter.OnCvSelectedListener {

    private RecyclerView recyclerView;
    private CvFilesAdapter adapter;
    private ArrayList<CvFile> cvList;
    private String token;
    private Button btnCancel;
    private Offre currentOffre;

    private static final String URL = "http://10.0.2.2:8000/api/cv-files";
    private static final int REQUEST_ADD_CV = 1002;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_cv_files);

        // Récupérer l'offre si fournie
        currentOffre = (Offre) getIntent().getSerializableExtra("offre");

        // Récupérer le token
        SharedPreferences prefs = getSharedPreferences("auth", MODE_PRIVATE);
        token = prefs.getString("token", null);

        if (token == null) {
            Toast.makeText(this, "Session expirée", Toast.LENGTH_LONG).show();
            finish();
            return;
        }

        recyclerView = findViewById(R.id.recyclerViewCvFiles);
        btnCancel = findViewById(R.id.btnCancel);

        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        cvList = new ArrayList<>();

        // IMPORTANT: Utiliser le constructeur correct avec le listener
        adapter = new CvFilesAdapter(this, cvList, this);
        recyclerView.setAdapter(adapter);

        btnCancel.setOnClickListener(v -> {
            setResult(RESULT_CANCELED);
            finish();
        });

        fetchCvFiles();
    }

    private void fetchCvFiles() {
        JsonArrayRequest request = new JsonArrayRequest(
                Request.Method.GET,
                URL,
                null,
                new Response.Listener<JSONArray>() {
                    @Override
                    public void onResponse(JSONArray response) {
                        try {
                            cvList.clear();
                            for (int i = 0; i < response.length(); i++) {
                                JSONObject obj = response.getJSONObject(i);
                                CvFile cv = new CvFile(
                                        obj.getInt("id"),
                                        obj.optString("file_name", "CV_" + obj.getInt("id")),
                                        obj.optString("file_path", "")
                                );
                                cvList.add(cv);
                            }
                            adapter.notifyDataSetChanged();

                            if (cvList.isEmpty()) {
                                Toast.makeText(CvFilesActivity.this,
                                        "Aucun CV trouvé", Toast.LENGTH_SHORT).show();
                            }
                        } catch (JSONException e) {
                            e.printStackTrace();
                            Toast.makeText(CvFilesActivity.this, "Erreur JSON", Toast.LENGTH_SHORT).show();
                        }
                    }
                },
                new Response.ErrorListener() {
                    @Override
                    public void onErrorResponse(VolleyError error) {
                        Toast.makeText(CvFilesActivity.this,
                                "Erreur réseau", Toast.LENGTH_LONG).show();
                    }
                }
        ) {
            @Override
            public Map<String, String> getHeaders() {
                Map<String, String> headers = new HashMap<>();
                headers.put("Authorization", "Bearer " + token);
                headers.put("Accept", "application/json");
                return headers;
            }
        };

        RequestQueue queue = Volley.newRequestQueue(this);
        queue.add(request);
    }

    // Implémentation de l'interface OnCvSelectedListener
    @Override
    public void onCvSelected(CvFile cvFile) {
        Intent resultIntent = new Intent();
        resultIntent.putExtra("selected_cv", cvFile);
        if (currentOffre != null) {
            resultIntent.putExtra("offre", currentOffre);
        }
        setResult(Activity.RESULT_OK, resultIntent);
        finish();
    }

    @Override
    public void onAddCvClicked() {
        // Ouvrir AddCvActivity
        Intent intent = new Intent(this, AddCvActivity.class);
        startActivityForResult(intent, REQUEST_ADD_CV);
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        if (requestCode == REQUEST_ADD_CV) {
            if (resultCode == Activity.RESULT_OK) {
                // CV ajouté avec succès
                Toast.makeText(this, "CV ajouté avec succès!", Toast.LENGTH_SHORT).show();

                // Rafraîchir la liste des CVs
                fetchCvFiles();

                // Si un CV a été sélectionné automatiquement, le retourner
                if (data != null && data.hasExtra("selectedCvFile")) {
                    CvFile newCv = (CvFile) data.getSerializableExtra("selectedCvFile");
                    onCvSelected(newCv);
                }
            } else if (resultCode == Activity.RESULT_CANCELED) {
                // L'utilisateur a annulé
                Toast.makeText(this, "Ajout annulé", Toast.LENGTH_SHORT).show();
            }
        }
    }
}