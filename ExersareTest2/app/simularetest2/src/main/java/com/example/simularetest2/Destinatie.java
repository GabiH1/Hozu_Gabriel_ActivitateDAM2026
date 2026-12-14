package com.example.simularetest2;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "destinatii")
public class Destinatie {
    @PrimaryKey(autoGenerate = true)
    int id;
    String oras;
    String categorie;
    boolean esteVizate;
    float rating;
    double buget;

    public Destinatie(String oras, String categorie, boolean esteVizate, float rating, double buget) {
        this.oras = oras;
        this.categorie = categorie;
        this.esteVizate = esteVizate;
        this.rating = rating;
        this.buget = buget;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getOras() {
        return oras;
    }

    public void setOras(String oras) {
        this.oras = oras;
    }

    public String getCategorie() {
        return categorie;
    }

    public void setCategorie(String categorie) {
        this.categorie = categorie;
    }

    public boolean isEsteVizate() {
        return esteVizate;
    }

    public void setEsteVizate(boolean esteVizate) {
        this.esteVizate = esteVizate;
    }

    public float getRating() {
        return rating;
    }

    public void setRating(float rating) {
        this.rating = rating;
    }

    public double getBuget() {
        return buget;
    }

    public void setBuget(double buget) {
        this.buget = buget;
    }

    @Override
    public String toString() {
        return "Destinatie{" +
                "id=" + id +
                ", oras='" + oras + '\'' +
                ", categorie='" + categorie + '\'' +
                ", esteVizate=" + esteVizate +
                ", rating=" + rating +
                ", buget=" + buget +
                '}';
    }
}
