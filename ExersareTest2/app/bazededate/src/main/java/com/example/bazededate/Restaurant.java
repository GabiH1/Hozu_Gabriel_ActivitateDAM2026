package com.example.bazededate;

import android.os.Parcel;
import android.os.Parcelable;

import androidx.room.Entity;
import androidx.room.Ignore;
import androidx.room.PrimaryKey;

@Entity(tableName="restaurante")
public class Restaurant implements Parcelable {
    @PrimaryKey(autoGenerate = true)
            int id;
    String nume;
    String tipBucatarie;
    String nivelPret;
    boolean areTerasa;
    boolean acceptaRezervari;
    float rating;

    public Restaurant(String nume, String tipBucatarie, String nivelPret, boolean areTerasa, boolean acceptaRezervari, float rating) {
        this.nume = nume;
        this.tipBucatarie = tipBucatarie;
        this.nivelPret = nivelPret;
        this.areTerasa = areTerasa;
        this.acceptaRezervari = acceptaRezervari;
        this.rating = rating;
    }

    @Ignore
    protected Restaurant(Parcel in) {
        id=in.readInt();
        nume = in.readString();
        tipBucatarie = in.readString();
        nivelPret = in.readString();
        areTerasa = in.readByte() != 0;
        acceptaRezervari = in.readByte() != 0;
        rating = in.readFloat();
    }

    @Override
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(id);
        dest.writeString(nume);
        dest.writeString(tipBucatarie);
        dest.writeString(nivelPret);
        dest.writeByte((byte) (areTerasa ? 1 : 0));
        dest.writeByte((byte) (acceptaRezervari ? 1 : 0));
        dest.writeFloat(rating);
    }

    @Override
    public int describeContents() {
        return 0;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public static final Creator<Restaurant> CREATOR = new Creator<Restaurant>() {
        @Override
        public Restaurant createFromParcel(Parcel in) {
            return new Restaurant(in);
        }

        @Override
        public Restaurant[] newArray(int size) {
            return new Restaurant[size];
        }
    };

    public String getNume() {
        return nume;
    }

    public void setNume(String nume) {
        this.nume = nume;
    }

    public String getTipBucatarie() {
        return tipBucatarie;
    }

    public void setTipBucatarie(String tipBucatarie) {
        this.tipBucatarie = tipBucatarie;
    }

    public String getNivelPret() {
        return nivelPret;
    }

    public void setNivelPret(String nivelPret) {
        this.nivelPret = nivelPret;
    }

    public boolean isAreTerasa() {
        return areTerasa;
    }

    public void setAreTerasa(boolean areTerasa) {
        this.areTerasa = areTerasa;
    }

    public boolean isAcceptaRezervari() {
        return acceptaRezervari;
    }

    public void setAcceptaRezervari(boolean acceptaRezervari) {
        this.acceptaRezervari = acceptaRezervari;
    }

    public float getRating() {
        return rating;
    }

    public void setRating(float rating) {
        this.rating = rating;
    }

    @Override
    public String toString() {
        return "Restaurant{" +
                "nume='" + nume + '\'' +
                ", tipBucatarie='" + tipBucatarie + '\'' +
                ", nivelPret='" + nivelPret + '\'' +
                ", areTerasa=" + areTerasa +
                ", acceptaRezervari=" + acceptaRezervari +
                ", rating=" + rating +
                '}';
    }
}
