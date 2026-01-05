package com.example.emploipub.activities;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.Log;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.android.volley.Request;
import com.android.volley.toolbox.JsonObjectRequest;
import com.android.volley.toolbox.Volley;
import com.example.emploipub.R;

import org.json.JSONException;
import org.json.JSONObject;

public class LoginActivity extends AppCompatActivity {

    private EditText etEmail, etPassword;
    private Button btnLogin;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        etEmail = findViewById(R.id.email);
        etPassword = findViewById(R.id.password);
        btnLogin = findViewById(R.id.btnLogin);

        btnLogin.setOnClickListener(v -> {

            String email = etEmail.getText().toString().trim();
            String password = etPassword.getText().toString().trim();

            if (email.isEmpty() || password.isEmpty()) {
                Toast.makeText(this, "Veuillez remplir tous les champs", Toast.LENGTH_SHORT).show();
                return;
            }

            String url = "http://10.0.2.2:8000/api/login";

            // 🔹 JSON envoyé à Laravel
            JSONObject jsonObject = new JSONObject();
            try {
                jsonObject.put("email", email);
                jsonObject.put("password", password);
            } catch (JSONException e) {
                e.printStackTrace();
            }

            // ✅ ICI SE PLACE JsonObjectRequest
            JsonObjectRequest request = new JsonObjectRequest(
                    Request.Method.POST,
                    url,
                    jsonObject,
                    response -> {
                        try {
                            String token = response.getString("token");
                            JSONObject user = response.getJSONObject("user");
                            String name = user.getString("name");

                            // ✅ SAUVEGARDE DU TOKEN
                            SharedPreferences prefs = getSharedPreferences("auth", MODE_PRIVATE);
                            SharedPreferences.Editor editor = prefs.edit();
                            editor.putString("token", token);
                            editor.apply();

                            Log.d("LOGIN_SUCCESS", "Token = " + token);

                            Toast.makeText(this, "Bienvenue " + name, Toast.LENGTH_SHORT).show();

                            // ➡️ ALLER VERS LES OFFRES
                            Intent intent = new Intent(LoginActivity.this, OffresActivity.class);
                            startActivity(intent);
                            finish();

                        } catch (JSONException e) {
                            e.printStackTrace();
                            Toast.makeText(this, "Erreur JSON", Toast.LENGTH_LONG).show();
                        }
                    },
                    error -> {
                        Log.e("LOGIN_ERROR", error.toString());
                        Toast.makeText(this, "Email ou mot de passe incorrect", Toast.LENGTH_LONG).show();
                    }
            );

            // 🔹 Envoi de la requête
            Volley.newRequestQueue(this).add(request);
        });
    }
}
