package com.example.emploipub.activities;

import android.app.Activity;
import android.app.ProgressDialog;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import com.example.emploipub.R;
import com.example.emploipub.models.CvFile;

public class AddCvActivity extends AppCompatActivity {

    private EditText etTitle;
    private Button btnSelectFile, btnSubmit, btnCancel;
    private Uri selectedFileUri;
    private ProgressDialog progressDialog;
    private int tempCvId = 1000; // Commencer à 1000 pour éviter les conflits

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_cv);

        etTitle = findViewById(R.id.etCvTitle);
        btnSelectFile = findViewById(R.id.btnSelectFile);
        btnSubmit = findViewById(R.id.btnUpload);
        btnCancel = findViewById(R.id.btnCancel);

        progressDialog = new ProgressDialog(this);
        progressDialog.setMessage("Ajout du CV en cours...");
        progressDialog.setCancelable(false);

        btnCancel.setOnClickListener(v -> {
            setResult(RESULT_CANCELED);
            finish();
        });

        btnSelectFile.setOnClickListener(v -> {
            Intent intent = new Intent(Intent.ACTION_GET_CONTENT);
            intent.setType("application/pdf");
            startActivityForResult(intent, 101);
        });

        btnSubmit.setOnClickListener(v -> {
            String title = etTitle.getText().toString().trim();
            if (title.isEmpty()) {
                Toast.makeText(this, "Veuillez saisir un titre pour le CV", Toast.LENGTH_SHORT).show();
                return;
            }

            if (selectedFileUri == null) {
                Toast.makeText(this, "Veuillez sélectionner un fichier PDF", Toast.LENGTH_SHORT).show();
                return;
            }

            // Simuler l'ajout du CV
            addCvSimulation(title);
        });
    }

    private void addCvSimulation(String title) {
        progressDialog.show();

        new Handler().postDelayed(() -> {
            progressDialog.dismiss();

            // Incrémenter l'ID temporaire
            tempCvId++;

            // Créer un nouveau CV
            CvFile cv = new CvFile(
                    tempCvId,
                    title,
                    "file:///cv_" + tempCvId + ".pdf"
            );

            // Retourner le résultat
            Intent resultIntent = new Intent();
            resultIntent.putExtra("selectedCvFile", cv);
            setResult(Activity.RESULT_OK, resultIntent);
            finish();

            Toast.makeText(this, "CV ajouté avec succès! (ID: " + tempCvId + ")", Toast.LENGTH_LONG).show();
        }, 1500); // 1.5 secondes de simulation
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 101 && resultCode == RESULT_OK && data != null) {
            selectedFileUri = data.getData();
            Toast.makeText(this, "Fichier PDF sélectionné", Toast.LENGTH_SHORT).show();
        }
    }
}