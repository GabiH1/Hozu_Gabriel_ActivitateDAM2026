package com.example.exersare2;

import android.os.Parcel;
import android.os.Parcelable;

import androidx.room.Entity;
import androidx.room.Ignore;
import androidx.room.PrimaryKey;

import java.io.Serializable;
@Entity(tableName = "hangare")
public class Hangar implements Parcelable {
    @PrimaryKey(autoGenerate = true)
    int id;

    String nume;
    int capacitate;
    boolean esteDisponibil;
    String tip;
    String locatie;
    float rating;
    boolean arePaza;

    @Ignore
    protected Hangar(Parcel in) {
        id = in.readInt();
        nume = in.readString();
        capacitate = in.readInt();
        esteDisponibil = in.readByte() != 0;
        tip = in.readString();
        locatie = in.readString();
        rating = in.readFloat();
        arePaza = in.readByte() != 0;
    }

    @Override
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(id);
        dest.writeString(nume);
        dest.writeInt(capacitate);
        dest.writeByte((byte) (esteDisponibil ? 1 : 0));
        dest.writeString(tip);
        dest.writeString(locatie);
        dest.writeFloat(rating);
        dest.writeByte((byte) (arePaza ? 1 : 0));
    }
    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }


    @Override
    public int describeContents() {
        return 0;
    }

    public static final Creator<Hangar> CREATOR = new Creator<Hangar>() {
        @Override
        public Hangar createFromParcel(Parcel in) {
            return new Hangar(in);
        }

        @Override
        public Hangar[] newArray(int size) {
            return new Hangar[size];
        }
    };

    public String getNume() {
        return nume;
    }

    public void setNume(String nume) {
        this.nume = nume;
    }

    public int getCapacitate() {
        return capacitate;
    }

    public void setCapacitate(int capacitate) {
        this.capacitate = capacitate;
    }

    public boolean isEsteDisponibil() {
        return esteDisponibil;
    }

    public void setEsteDisponibil(boolean esteDisponibil) {
        this.esteDisponibil = esteDisponibil;
    }

    public String getTip() {
        return tip;
    }

    public void setTip(String tip) {
        this.tip = tip;
    }

    public String getLocatie() {
        return locatie;
    }

    public void setLocatie(String locatie) {
        this.locatie = locatie;
    }

    public float getRating() {
        return rating;
    }

    public void setRating(float rating) {
        this.rating = rating;
    }

    public boolean isArePaza() {
        return arePaza;
    }

    public void setArePaza(boolean arePaza) {
        this.arePaza = arePaza;
    }

    public Hangar(String nume, int capacitate, boolean esteDisponibil, String tip, String locatie, float rating, boolean arePaza) {
        this.nume = nume;
        this.capacitate = capacitate;
        this.esteDisponibil = esteDisponibil;
        this.tip = tip;
        this.locatie = locatie;
        this.rating = rating;
        this.arePaza = arePaza;
    }

    @Override
    public String toString() {
        return "Hangar{" +
                "nume='" + nume + '\'' +
                ", capacitate=" + capacitate +
                ", esteDisponibil=" + esteDisponibil +
                ", tip='" + tip + '\'' +
                ", locatie='" + locatie + '\'' +
                ", rating=" + rating +
                ", arePaza=" + arePaza +
                '}';
    }
}
