package com.example.emploipub.adapters;

import android.content.Context;
import android.content.SharedPreferences;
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
import com.example.emploipub.models.Candidature;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class CandidaturesAdapter extends RecyclerView.Adapter<CandidaturesAdapter.ViewHolder> {

    private ArrayList<Candidature> list;
    private Context context;

    public CandidaturesAdapter(Context context, ArrayList<Candidature> list) {
        this.context = context;
        this.list = list;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(context)
                .inflate(R.layout.item_candidature, parent, false);
        return new ViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Candidature c = list.get(position);
        holder.tvTitle.setText(c.getOffreTitle());
        holder.tvMessage.setText(c.getMessage());

        holder.btnDelete.setOnClickListener(v -> deleteCandidature(c.getId(), position));
    }

    private void deleteCandidature(int id, int position) {
        String url = "http://10.0.2.2:8000/api/candidatures/" + id;

        StringRequest request = new StringRequest(
                Request.Method.DELETE,
                url,
                response -> {
                    list.remove(position);
                    notifyItemRemoved(position);
                    Toast.makeText(context, "Candidature supprimée", Toast.LENGTH_SHORT).show();
                },
                error -> Toast.makeText(context, "Erreur suppression", Toast.LENGTH_LONG).show()
        ) {
            @Override
            public Map<String, String> getHeaders() {
                SharedPreferences prefs = context.getSharedPreferences("auth", Context.MODE_PRIVATE);
                String token = prefs.getString("token", null);

                Map<String, String> headers = new HashMap<>();
                headers.put("Authorization", "Bearer " + token);
                headers.put("Accept", "application/json");
                return headers;
            }
        };

        Volley.newRequestQueue(context).add(request);
    }

    @Override
    public int getItemCount() {
        return list.size();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvTitle, tvMessage;
        Button btnDelete;

        ViewHolder(View itemView) {
            super(itemView);
            tvTitle = itemView.findViewById(R.id.tvOffreTitle);
            tvMessage = itemView.findViewById(R.id.tvMessage);
            btnDelete = itemView.findViewById(R.id.btnDelete);
        }
    }
}
