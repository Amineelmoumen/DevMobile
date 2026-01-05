package com.example.emploipub.models;

import java.io.Serializable;

public class CvFile implements Serializable {
    private int id;
    private String fileName;
    private String fileUrl;

    public CvFile(int id, String fileName, String fileUrl) {
        this.id = id;
        this.fileName = fileName;
        this.fileUrl = fileUrl;
    }

    // Getters
    public int getId() {
        return id;
    }

    public String getFileName() {
        return fileName;
    }

    public String getFileUrl() {
        return fileUrl;
    }

    // Setters (optionnels mais recommandés)
    public void setId(int id) {
        this.id = id;
    }

    public void setFileName(String fileName) {
        this.fileName = fileName;
    }

    public void setFileUrl(String fileUrl) {
        this.fileUrl = fileUrl;
    }

    // Méthode utilitaire pour obtenir le nom d'affichage
    public String getDisplayName() {
        if (fileName != null && !fileName.isEmpty()) {
            return fileName;
        }
        return "CV_" + id;
    }

    @Override
    public String toString() {
        return getDisplayName();
    }
}