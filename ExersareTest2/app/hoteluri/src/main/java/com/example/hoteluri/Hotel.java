package com.example.hoteluri;

import android.os.Parcel;
import android.os.Parcelable;

import androidx.room.Entity;
import androidx.room.Ignore;
import androidx.room.PrimaryKey;

@Entity(tableName = "hotel")
public class Hotel implements Parcelable {
    @PrimaryKey
    private int id;
    private String nume;
    private float pretNoapte;
    private boolean areMicDejun;
    private String oras;
    private int stele;

    public int getId() {
        return id;
    }

    @Override
    public String toString() {
        return "Hotel{" +
                "id=" + id +
                ", nume='" + nume + '\'' +
                ", pretNoapte=" + pretNoapte +
                ", areMicDejun=" + areMicDejun +
                ", oras='" + oras + '\'' +
                ", stele=" + stele +
                '}';
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNume() {
        return nume;
    }

    public void setNume(String nume) {
        this.nume = nume;
    }

    public float getPretNoapte() {
        return pretNoapte;
    }

    public void setPretNoapte(float pretNoapte) {
        this.pretNoapte = pretNoapte;
    }

    public boolean isAreMicDejun() {
        return areMicDejun;
    }

    public void setAreMicDejun(boolean areMicDejun) {
        this.areMicDejun = areMicDejun;
    }

    public String getOras() {
        return oras;
    }

    public void setOras(String oras) {
        this.oras = oras;
    }

    public int getStele() {
        return stele;
    }

    public void setStele(int stele) {
        this.stele = stele;
    }

    public Hotel(int id, String nume, float pretNoapte, boolean areMicDejun, String oras, int stele) {
        this.id = id;
        this.nume = nume;
        this.pretNoapte = pretNoapte;
        this.areMicDejun = areMicDejun;
        this.oras = oras;
        this.stele = stele;
    }

    @Ignore
    protected Hotel(Parcel in) {
        id = in.readInt();
        nume = in.readString();
        pretNoapte = in.readFloat();
        areMicDejun = in.readByte() != 0;
        oras = in.readString();
        stele = in.readInt();
    }

    @Override
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(id);
        dest.writeString(nume);
        dest.writeFloat(pretNoapte);
        dest.writeByte((byte) (areMicDejun ? 1 : 0));
        dest.writeString(oras);
        dest.writeInt(stele);
    }

    @Override
    public int describeContents() {
        return 0;
    }

    public static final Creator<Hotel> CREATOR = new Creator<Hotel>() {
        @Override
        public Hotel createFromParcel(Parcel in) {
            return new Hotel(in);
        }

        @Override
        public Hotel[] newArray(int size) {
            return new Hotel[size];
        }
    };
}
