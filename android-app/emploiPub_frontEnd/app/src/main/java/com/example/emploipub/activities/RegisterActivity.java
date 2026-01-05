package com.example.emploipub.activities;

import android.os.Bundle;
import android.util.Log;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.android.volley.Request;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;
import com.example.emploipub.R;

import org.json.JSONException;
import org.json.JSONObject;

import java.util.HashMap;
import java.util.Map;

public class RegisterActivity extends AppCompatActivity {

    private EditText etName, etEmail, etPassword;
    private Button btnRegister;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        // Liaison avec le layout
        etName = findViewById(R.id.name);
        etEmail = findViewById(R.id.email);
        etPassword = findViewById(R.id.password);
        btnRegister = findViewById(R.id.btnRegister);

        btnRegister.setOnClickListener(v -> {
            String name = etName.getText().toString().trim();
            String email = etEmail.getText().toString().trim();
            String password = etPassword.getText().toString().trim();

            if (name.isEmpty() || email.isEmpty() || password.isEmpty()) {
                Toast.makeText(this, "Veuillez remplir tous les champs", Toast.LENGTH_SHORT).show();
                return;
            }

            // URL de l'API Laravel
            String url = "http://10.0.2.2:8000/api/register";

            // Création de la requête POST
            StringRequest request = new StringRequest(Request.Method.POST, url,
                    response -> {
                        Log.d("RegisterActivity", "Réponse Laravel : " + response);
                        try {
                            JSONObject json = new JSONObject(response);
                            JSONObject user = json.getJSONObject("user");
                            String userName = user.getString("name");
                            String token = json.getString("token");

                            Toast.makeText(this, "Compte créé : " + userName, Toast.LENGTH_LONG).show();
                            Log.d("RegisterActivity", "Token : " + token);

                        } catch (JSONException e) {
                            e.printStackTrace();
                            Toast.makeText(this, "Erreur parsing JSON : " + e.getMessage(), Toast.LENGTH_LONG).show();
                        }
                    },
                    error -> {
                        String body = "";
                        if (error.networkResponse != null && error.networkResponse.data != null) {
                            body = new String(error.networkResponse.data);
                        }
                        Log.e("RegisterActivity", "Erreur Volley : " + error.toString() + "\nBody: " + body);
                        Toast.makeText(this, "Erreur réseau : " + body, Toast.LENGTH_LONG).show();
                    }) {
                @Override
                protected Map<String, String> getParams() {
                    Map<String, String> params = new HashMap<>();
                    params.put("name", name);
                    params.put("email", email);
                    params.put("password", password);
                    return params;
                }
            };

            // Envoi de la requête
            Volley.newRequestQueue(this).add(request);
        });
    }
}
