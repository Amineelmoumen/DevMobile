package com.example.emploipub.adapters;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.emploipub.R;
import com.example.emploipub.activities.CvFilesActivity;
import com.example.emploipub.activities.SubmitApplicationActivity;
import com.example.emploipub.models.CvFile;
import com.example.emploipub.models.Offre;

import java.util.ArrayList;

public class OffresAdapter extends RecyclerView.Adapter<OffresAdapter.OffreViewHolder> {

    private ArrayList<Offre> offreList;
    private Context context;
    private CvFile selectedCvFile;
    private OnCvSelectionNeededListener cvSelectionListener;

    // Interface simplifiée
    public interface OnCvSelectionNeededListener {
        void onCvSelectionNeeded(Offre offre);
    }

    public OffresAdapter(Context context, ArrayList<Offre> offreList) {
        this.context = context;
        this.offreList = offreList;
        this.selectedCvFile = null;

        if (context instanceof OnCvSelectionNeededListener) {
            this.cvSelectionListener = (OnCvSelectionNeededListener) context;
        }
    }

    public void setSelectedCvFile(CvFile cvFile) {
        this.selectedCvFile = cvFile;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public OffreViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_offre, parent, false);
        return new OffreViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull OffreViewHolder holder, int position) {
        Offre offre = offreList.get(position);

        holder.tvTitle.setText(offre.getTitle());
        holder.tvCompany.setText("Entreprise: " + offre.getCompany());
        holder.tvCity.setText("Ville: " + offre.getCity());
        holder.tvSalary.setText("Salaire: " + offre.getSalary());
        holder.tvDeadline.setText("Date limite: " + offre.getDeadline());

        if (selectedCvFile != null) {
            holder.tvSelectedCv.setText("CV sélectionné: " + selectedCvFile.getFileName());
            holder.tvSelectedCv.setVisibility(View.VISIBLE);
        } else {
            holder.tvSelectedCv.setVisibility(View.GONE);
        }

        holder.btnPostuler.setOnClickListener(v -> {
            if (selectedCvFile == null) {
                Toast.makeText(context, "Veuillez d'abord sélectionner un CV", Toast.LENGTH_SHORT).show();

                if (cvSelectionListener != null) {
                    cvSelectionListener.onCvSelectionNeeded(offre);
                } else {
                    // Fallback si pas de listener
                    Intent intent = new Intent(context, CvFilesActivity.class);
                    intent.putExtra("offre", offre);
                    ((Activity) context).startActivity(intent);
                }
            } else {
                // Aller à SubmitApplicationActivity
                Intent intent = new Intent(context, SubmitApplicationActivity.class);
                intent.putExtra("offre", offre);
                intent.putExtra("selectedCvFile", selectedCvFile);
                context.startActivity(intent);
            }
        });

        holder.btnChangeCv.setOnClickListener(v -> {
            if (cvSelectionListener != null) {
                cvSelectionListener.onCvSelectionNeeded(offre);
            } else {
                // Fallback si pas de listener
                Intent intent = new Intent(context, CvFilesActivity.class);
                intent.putExtra("offre", offre);
                ((Activity) context).startActivity(intent);
            }
        });
    }

    @Override
    public int getItemCount() {
        return offreList.size();
    }

    static class OffreViewHolder extends RecyclerView.ViewHolder {
        TextView tvTitle, tvCompany, tvCity, tvSalary, tvDeadline, tvSelectedCv;
        Button btnPostuler, btnChangeCv;

        public OffreViewHolder(@NonNull View itemView) {
            super(itemView);
            tvTitle = itemView.findViewById(R.id.tvTitle);
            tvCompany = itemView.findViewById(R.id.tvCompany);
            tvCity = itemView.findViewById(R.id.tvCity);
            tvSalary = itemView.findViewById(R.id.tvSalary);
            tvDeadline = itemView.findViewById(R.id.tvDeadline);
            tvSelectedCv = itemView.findViewById(R.id.tvSelectedCv);
            btnPostuler = itemView.findViewById(R.id.btnPostuler);
            btnChangeCv = itemView.findViewById(R.id.btnChangeCv);
        }
    }
}