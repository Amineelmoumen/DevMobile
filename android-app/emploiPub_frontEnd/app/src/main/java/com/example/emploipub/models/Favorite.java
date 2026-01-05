package com.example.emploipub.models;

import java.io.Serializable;

public class Favorite implements Serializable {

    private int id;
    private int user_id;
    private int offre_id;
    private Offre offre; // relation (optionnelle)

    public Favorite(int id, int user_id, int offre_id, Offre offre) {
        this.id = id;
        this.user_id = user_id;
        this.offre_id = offre_id;
        this.offre = offre;
    }

    // GETTERS
    public int getId() {
        return id;
    }

    public int getUserId() {
        return user_id;
    }

    public int getOffreId() {
        return offre_id;
    }

    public Offre getOffre() {
        return offre;
    }
}
