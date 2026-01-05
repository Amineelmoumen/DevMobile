package com.example.emploipub.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.android.volley.Request;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;
import com.example.emploipub.R;
import com.example.emploipub.models.CvFile;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class CvFilesAdapter extends RecyclerView.Adapter<CvFilesAdapter.CvViewHolder> {

    private ArrayList<CvFile> cvList;
    private Context context;
    private OnCvSelectedListener cvSelectedListener;

    // Interface pour la sélection et ajout de CV
    public interface OnCvSelectedListener {
        void onCvSelected(CvFile cvFile);
        void onAddCvClicked();
    }

    // Constructeur avec liste et listener
    public CvFilesAdapter(Context context, ArrayList<CvFile> cvList, OnCvSelectedListener listener) {
        this.context = context;
        this.cvList = cvList;
        this.cvSelectedListener = listener;
    }

    // Constructeur simplifié (sans listener)
    public CvFilesAdapter(Context context, ArrayList<CvFile> cvList) {
        this.context = context;
        this.cvList = cvList;
        this.cvSelectedListener = null;
    }

    @NonNull
    @Override
    public CvViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_cv_file, parent, false);
        return new CvViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull CvViewHolder holder, int position) {
        if (position == cvList.size()) {
            // Dernière position - Afficher le bouton "Ajouter un CV"
            holder.tvName.setVisibility(View.GONE);
            holder.btnDelete.setVisibility(View.GONE);
            holder.btnAddCv.setVisibility(View.VISIBLE);

            holder.btnAddCv.setOnClickListener(v -> {
                if (cvSelectedListener != null) {
                    cvSelectedListener.onAddCvClicked();
                } else {
                    // Fallback si pas de listener
                    Toast.makeText(context, "Fonctionnalité non disponible", Toast.LENGTH_SHORT).show();
                }
            });

            return;
        }

        // Position normale - Afficher un CV
        CvFile cv = cvList.get(position);
        holder.tvName.setVisibility(View.VISIBLE);
        holder.btnDelete.setVisibility(View.VISIBLE);
        holder.btnAddCv.setVisibility(View.GONE);

        holder.tvName.setText(cv.getFileName());

        // Sélectionner ce CV
        holder.itemView.setOnClickListener(v -> {
            if (cvSelectedListener != null) {
                cvSelectedListener.onCvSelected(cv);
            } else {
                // Fallback si pas de listener
                Toast.makeText(context, "Sélection non disponible", Toast.LENGTH_SHORT).show();
            }
        });

        // Supprimer ce CV
        holder.btnDelete.setOnClickListener(v -> {
            deleteCvFile(cv.getId(), position);
        });
    }

    private void deleteCvFile(int cvId, int position) {
        String url = "http://10.0.2.2:8000/api/cv-files/" + cvId;

        StringRequest request = new StringRequest(
                Request.Method.DELETE,
                url,
                response -> {
                    cvList.remove(position);
                    notifyItemRemoved(position);
                    Toast.makeText(context, "CV supprimé", Toast.LENGTH_SHORT).show();
                },
                error -> {
                    Toast.makeText(context, "Erreur lors de la suppression", Toast.LENGTH_LONG).show();
                }
        ) {
            @Override
            public Map<String, String> getHeaders() {
                Map<String, String> headers = new HashMap<>();
                // Ajouter le token d'authentification
                return headers;
            }
        };

        Volley.newRequestQueue(context).add(request);
    }

    @Override
    public int getItemCount() {
        // +1 pour le bouton "Ajouter un CV"
        return cvList.size() + 1;
    }

    static class CvViewHolder extends RecyclerView.ViewHolder {
        TextView tvName;
        Button btnDelete, btnAddCv;

        public CvViewHolder(@NonNull View itemView) {
            super(itemView);
            tvName = itemView.findViewById(R.id.tvCvName);
            btnDelete = itemView.findViewById(R.id.btnDeleteCv);
            btnAddCv = itemView.findViewById(R.id.btnAddCv);
        }
    }
}