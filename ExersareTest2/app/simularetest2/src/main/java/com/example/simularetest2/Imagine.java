package com.example.simularetest2;

import android.graphics.Bitmap;

public class Imagine {
    private String descriere;
    private Bitmap imagine;
    private String link;

    public Imagine(String descriere, Bitmap imagine, String link) {
        this.descriere = descriere;
        this.imagine = imagine;
        this.link = link;
    }

    public String getDescriere() {
        return descriere;
    }

    public void setDescriere(String descriere) {
        this.descriere = descriere;
    }

    public Bitmap getImagine() {
        return imagine;
    }

    public void setImagine(Bitmap imagine) {
        this.imagine = imagine;
    }

    public String getLink() {
        return link;
    }

    public void setLink(String link) {
        this.link = link;
    }
}
