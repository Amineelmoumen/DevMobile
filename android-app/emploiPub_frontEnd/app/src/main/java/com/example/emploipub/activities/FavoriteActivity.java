package com.example.emploipub.activities;
import android.os.Bundle;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.android.volley.Request;
import com.android.volley.toolbox.JsonArrayRequest;
import com.android.volley.toolbox.Volley;
import com.example.emploipub.R;
import com.example.emploipub.adapters.FavoriteAdapter;
import com.example.emploipub.models.Offre;
import com.example.emploipub.network.ApiClient;

import org.json.JSONObject;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class FavoriteActivity extends AppCompatActivity {

    RecyclerView recyclerView;
    FavoriteAdapter adapter;
    List<Offre> favoriteList = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_favorite);

        recyclerView = findViewById(R.id.recyclerFavorites);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        adapter = new FavoriteAdapter(this, favoriteList);
        recyclerView.setAdapter(adapter);

        loadFavorites();
    }

    private void loadFavorites() {

        String token = getSharedPreferences("auth", MODE_PRIVATE)
                .getString("token", null);

        if (token == null) {
            Toast.makeText(this, "Utilisateur non connecté", Toast.LENGTH_SHORT).show();
            return;
        }

        String url = ApiClient.BASE_URL + "favorites";

        JsonArrayRequest request = new JsonArrayRequest(
                Request.Method.GET,
                url,
                null,
                response -> {
                    favoriteList.clear();
                    try {
                        for (int i = 0; i < response.length(); i++) {
                            JSONObject fav = response.getJSONObject(i);
                            JSONObject offre = fav.getJSONObject("offre");

                            Offre o = new Offre(
                                    offre.getInt("id"),
                                    offre.getString("title"),
                                    offre.getString("description"),
                                    offre.getString("company"),
                                    offre.getString("city"),
                                    offre.getString("salary"),
                                    offre.getString("deadline")

                            );
                            favoriteList.add(o);
                        }
                        adapter.notifyDataSetChanged();
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                },
                error -> Toast.makeText(this, "Erreur chargement favoris", Toast.LENGTH_SHORT).show()
        ) {
            @Override
            public Map<String, String> getHeaders() {
                Map<String, String> headers = new HashMap<>();
                headers.put("Authorization", "Bearer " + token);
                headers.put("Accept", "application/json");
                return headers;
            }
        };

        Volley.newRequestQueue(this).add(request);
    }
}
