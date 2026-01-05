package com.example.emploipub.models;

import java.io.Serializable;

public class Candidature implements Serializable {
    private int id;
    private int offreId;
    private int cvFileId;
    private String status;
    private String message;
    private String offreTitle;
    private Offre offre;
    private CvFile cvFile;

    // Constructeur pour les données de base
    public Candidature(int id, String offreTitle, String message, String status) {
        this.id = id;
        this.offreTitle = offreTitle;
        this.message = message;
        this.status = status;
    }

    // Constructeur complet
    public Candidature(int id, int offreId, int cvFileId, String status,
                       String message, Offre offre, CvFile cvFile) {
        this.id = id;
        this.offreId = offreId;
        this.cvFileId = cvFileId;
        this.status = status;
        this.message = message;
        this.offre = offre;
        this.cvFile = cvFile;

        if (offre != null) {
            this.offreTitle = offre.getTitle();
        }
    }

    // Getters
    public int getId() {
        return id;
    }

    public int getOffreId() {
        return offreId;
    }

    public int getCvFileId() {
        return cvFileId;
    }

    public String getStatus() {
        return status;
    }

    public String getMessage() {
        return message;
    }

    public String getOffreTitle() {
        if (offreTitle != null) {
            return offreTitle;
        } else if (offre != null) {
            return offre.getTitle();
        }
        return "Offre inconnue";
    }

    public Offre getOffre() {
        return offre;
    }

    public CvFile getCvFile() {
        return cvFile;
    }

    // Setters
    public void setId(int id) {
        this.id = id;
    }

    public void setOffreId(int offreId) {
        this.offreId = offreId;
    }

    public void setCvFileId(int cvFileId) {
        this.cvFileId = cvFileId;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public void setOffreTitle(String offreTitle) {
        this.offreTitle = offreTitle;
    }

    public void setOffre(Offre offre) {
        this.offre = offre;
        if (offre != null) {
            this.offreTitle = offre.getTitle();
        }
    }

    public void setCvFile(CvFile cvFile) {
        this.cvFile = cvFile;
    }

    // Méthode utilitaire pour obtenir le statut formaté
    public String getStatusFormatted() {
        if (status == null) return "En attente";

        switch (status.toLowerCase()) {
            case "en_attente":
                return "En attente";
            case "acceptee":
                return "Acceptée";
            case "refusee":
                return "Refusée";
            case "en_cours":
                return "En cours d'examen";
            default:
                return status;
        }
    }

    @Override
    public String toString() {
        return "Candidature pour: " + getOffreTitle() + " - " + getStatusFormatted();
    }
}